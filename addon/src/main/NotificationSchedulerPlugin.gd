#
# Copyright (c) 2024-present Godot Mobile Plugins (https://github.com/godot-mobile-plugins)
#

@tool
extends EditorPlugin

const PLUGIN_NAME: String = "@pluginName@"
const RESULT_ACTIVITY_CLASS_PATH: String = "@resultClass@"
const NOTIFICATION_RECEIVER_CLASS_PATH: String = "@notificationReceiverClass@"
const CANCEL_RECEIVER_CLASS_PATH: String = "@cancelReceiverClass@"
const BOOT_RECEIVER_CLASS_PATH: String = "@bootReceiverClass@"
const ANDROID_DEPENDENCIES: Array = [ @androidDependencies@ ]
const IOS_PLATFORM_VERSION: String = "@iosPlatformVersion@"
const IOS_FRAMEWORKS: Array = [ @iosFrameworks@ ]
const IOS_EMBEDDED_FRAMEWORKS: Array = [ @iosEmbeddedFrameworks@ ]
const IOS_LINKER_FLAGS: Array = [ @iosLinkerFlags@ ]
const IOS_BUNDLE_FILES: Array = [ @iosBundleFiles@ ]
const SPM_DEPENDENCIES: Array = [ @spmDependencies@ ]
const GMP_MENU_PLUGIN_CFG: String = "res://addons/GMPShared/menu/plugin.cfg"

var android_export_plugin: AndroidExportPlugin
var ios_export_plugin: IosExportPlugin


func _enter_tree() -> void:
	android_export_plugin = AndroidExportPlugin.new()
	add_export_plugin(android_export_plugin)
	ios_export_plugin = IosExportPlugin.new()
	add_export_plugin(ios_export_plugin)


func _enable_plugin() -> void:
	# Enable the bundled GMP Menu together with this plugin
	if FileAccess.file_exists(GMP_MENU_PLUGIN_CFG) and not EditorInterface.is_plugin_enabled(GMP_MENU_PLUGIN_CFG):
		EditorInterface.set_plugin_enabled(GMP_MENU_PLUGIN_CFG, true)


func _exit_tree() -> void:
	remove_export_plugin(android_export_plugin)
	android_export_plugin = null
	remove_export_plugin(ios_export_plugin)
	ios_export_plugin = null


class AndroidExportPlugin extends EditorExportPlugin:
	const PLUGIN_ASSETS_DIRECTORY = "res://assets/%s/android" % PLUGIN_NAME
	const ANDROID_RES_DIRECTORY = "res://android/build/res"


	func _supports_platform(platform: EditorExportPlatform) -> bool:
		return platform is EditorExportPlatformAndroid


	func _get_android_libraries(_platform: EditorExportPlatform, debug: bool) -> PackedStringArray:
		if debug:
			return PackedStringArray(["%s/bin/debug/%s-debug.aar" % [PLUGIN_NAME, PLUGIN_NAME]])

		return PackedStringArray(["%s/bin/release/%s-release.aar" % [PLUGIN_NAME, PLUGIN_NAME]])


	func _get_name() -> String:
		return PLUGIN_NAME


	func _export_begin(_features: PackedStringArray, _is_debug: bool, path: String, _flags: int) -> void:
		if _supports_platform(get_export_platform()):
			if not DirAccess.dir_exists_absolute(PLUGIN_ASSETS_DIRECTORY):
				# Without these assets the default notification icon is missing from the APK.
				# Report it in the export log too, not only in the editor output.
				var __message := ("%s's assets directory not found: \"%s\". Notifications that use the default icon"
						+ " will be shown with the app icon instead. Reinstall the plugin from its release archive.") \
						% [PLUGIN_NAME, PLUGIN_ASSETS_DIRECTORY]
				GmpLogger.log_error(__message)
				get_export_platform().add_message(EditorExportPlatform.EXPORT_MESSAGE_ERROR, PLUGIN_NAME, __message)
			else:
				# copy notification assets
				_copy(PLUGIN_ASSETS_DIRECTORY, ANDROID_RES_DIRECTORY)


	func _get_android_dependencies(_platform: EditorExportPlatform, _debug: bool) -> PackedStringArray:
		return PackedStringArray(ANDROID_DEPENDENCIES)


	func _get_android_manifest_application_element_contents(platform: EditorExportPlatform, debug: bool) -> String:
		var __contents: String = ""

		__contents += """
			<activity
				android:name="%s"
				android:theme="@style/Theme.AppCompat.NoActionBar"
				android:excludeFromRecents="true"
				android:launchMode="singleTask"
				android:noHistory="true"
				android:taskAffinity="" />
			""" % RESULT_ACTIVITY_CLASS_PATH

		__contents += """
			<receiver
				android:name="%s"
				android:enabled="true"
				android:exported="false"
				android:process=":godot_notification_receiver" />
			""" % NOTIFICATION_RECEIVER_CLASS_PATH

		__contents += """
			<receiver
				android:name="%s"
				android:enabled="true"
				android:exported="false" />
			""" % CANCEL_RECEIVER_CLASS_PATH

		__contents += """
			<receiver
				android:name="%s"
				android:enabled="true"
				android:exported="false">
				<intent-filter>
					<action android:name="android.intent.action.BOOT_COMPLETED" />
					<action android:name="android.intent.action.QUICKBOOT_POWERON" />
				</intent-filter>
			</receiver>
			""" % BOOT_RECEIVER_CLASS_PATH

		return __contents


	func _copy(a_source_path: String, a_dest_path: String) -> void:
		GmpLogger.log_info("Copying \"%s\" to \"%s\"" % [a_source_path, a_dest_path])

		var __base_path: String = a_dest_path.get_base_dir()

		if not DirAccess.dir_exists_absolute(__base_path):
			var __result: int = DirAccess.make_dir_recursive_absolute(__base_path)
			if __result != OK:
				GmpLogger.log_error("Error %d when creating destination path \"%s\". Skipping."
						% [__result, __base_path])
				return

		if DirAccess.dir_exists_absolute(a_source_path):
			var sub_paths: PackedStringArray = DirAccess.get_files_at(a_source_path)
			sub_paths.append_array(DirAccess.get_directories_at(a_source_path))

			for sub_path in sub_paths:
				if not sub_path.ends_with(".import") and not sub_path.ends_with(".uid"):
					var __full_source_path = a_source_path.path_join(sub_path)
					if DirAccess.dir_exists_absolute(__full_source_path) or \
							FileAccess.file_exists(__full_source_path):
						_copy(__full_source_path, a_dest_path.path_join(sub_path))
					else:
						GmpLogger.log_error("Asset path not found: %s" % __full_source_path)
			return

		var __source_data: PackedByteArray = FileAccess.get_file_as_bytes(a_source_path)
		if not len(__source_data):
			GmpLogger.log_error("Failed reading \"%s\" or file is empty! Skipping." % a_source_path)
			return

		var __dest_file: FileAccess = FileAccess.open(a_dest_path, FileAccess.WRITE)
		if not __dest_file:
			GmpLogger.log_error("Error %d opening destination \"%s\" for writing! Skipping." %
					[FileAccess.get_open_error(), a_dest_path])
			return

		__dest_file.store_buffer(__source_data)
		__dest_file.close()


class IosExportPlugin extends EditorExportPlugin:
	var _spm_dependencies: Array[SpmDependency] = []


	func _supports_platform(platform: EditorExportPlatform) -> bool:
		return platform is EditorExportPlatformIOS


	func _get_name() -> String:
		return PLUGIN_NAME


	func _export_begin(_features: PackedStringArray, _is_debug: bool, _path: String,
			_flags: int) -> void:
		if _supports_platform(get_export_platform()):
			for __framework in IOS_FRAMEWORKS:
				add_apple_embedded_platform_framework(__framework)

			for __framework in IOS_EMBEDDED_FRAMEWORKS:
				add_apple_embedded_platform_embedded_framework(__framework)

			for __flag in IOS_LINKER_FLAGS:
				add_apple_embedded_platform_linker_flags(__flag)

			for __bundle_file in IOS_BUNDLE_FILES:
				add_apple_embedded_platform_bundle_file(__bundle_file)

			_spm_dependencies.clear()
			for __spm_dep in SPM_DEPENDENCIES:
				_spm_dependencies.append(SpmDependency.new(__spm_dep))
			_spm_dependencies.append_array(_get_extra_dependencies())

			if _spm_dependencies.is_empty():
				GmpLogger.log_info("No SPM dependencies to add. Skipping.")
			else:
				GmpLogger.log_info("Adding %d SPM dependencies." % _spm_dependencies.size())
				for __spm_dep: SpmDependency in _spm_dependencies:
					add_apple_embedded_platform_spm_package(__spm_dep.get_url(),
							__spm_dep.get_version(),
							PackedStringArray(__spm_dep.get_products()))
					GmpLogger.log_info("Added SPM dependency %s" % __spm_dep.format_to_string())

			# Copy bundled images for iOS if they exist
			var __ios_assets_path = "res://assets/%s/ios" % PLUGIN_NAME
			if DirAccess.dir_exists_absolute(__ios_assets_path):
				var __bundle_files: PackedStringArray = DirAccess.get_files_at(__ios_assets_path)

				for __bundle_file in __bundle_files:
					if not __bundle_file.ends_with(".import") and not __bundle_file.ends_with(".uid"):
						var __full_source_path = __ios_assets_path.path_join(__bundle_file)
						add_apple_embedded_platform_bundle_file(__full_source_path)
						GmpLogger.log_info("Added iOS bundle file \"%s\"." % __full_source_path)
			else:
				GmpLogger.log_info("No iOS assets directory found for plugin. Skipping adding bundle files.")


	func _end_generate_apple_embedded_project(path: String, will_build_archive: bool) -> void:
		GmpLogger.log_info("Apple export project generated at: %s. Will build archive: %s"
				% [path, str(will_build_archive)])


	func _get_extra_dependencies() -> Array[SpmDependency]:
		var __extra_dependencies:= [] as Array[SpmDependency]

		# Add any extra SPM dependencies here.

		return __extra_dependencies

