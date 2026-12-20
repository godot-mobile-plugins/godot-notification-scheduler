#
# Copyright (c) 2026-present Godot Mobile Plugins (https://github.com/godot-mobile-plugins)
#

# Checks that the generated addon files load in headless Godot without errors.
extends IntegrationTest

const ADDON_DIR: String = "res://addons/NotificationSchedulerPlugin"
const SHARED_DIR: String = "res://addons/GMPShared"
const PLUGIN_NAME: String = "NotificationSchedulerPlugin"
const TOKEN_PATTERN: String = "@[A-Za-z]+@"
const GMP_MENU_DIR: String = "res://addons/GMPShared/menu"


func test_plugin_cfg_points_to_editor_plugin_script() -> void:
	var __config: ConfigFile = ConfigFile.new()
	assert_eq(__config.load(ADDON_DIR.path_join("plugin.cfg")), OK, "plugin.cfg must be readable")
	assert_eq(__config.get_value("plugin", "script", ""), "%s.gd" % PLUGIN_NAME)
	assert_true(
		FileAccess.file_exists(ADDON_DIR.path_join(__config.get_value("plugin", "script", ""))),
		"script referenced by plugin.cfg must exist"
	)


func test_generated_files_have_no_unreplaced_tokens() -> void:
	var __regex: RegEx = RegEx.create_from_string(TOKEN_PATTERN)
	for __dir in [ADDON_DIR, SHARED_DIR]:
		for __file in _list_files(__dir):
			if __file.get_extension() in ["gd", "cfg", "json"]:
				var __match: RegExMatch = __regex.search(FileAccess.get_file_as_string(__file))
				assert_true(__match == null, "%s contains token %s" % [__file, __match.get_string() if __match else ""])


func test_plugin_classes_are_registered() -> void:
	var __classes: Array[String] = []
	for __entry in ProjectSettings.get_global_class_list():
		__classes.append(__entry["class"])
	assert_true("NotificationScheduler" in __classes, "class_name NotificationScheduler must be registered")
	assert_true("GmpLogger" in __classes, "class_name GmpLogger must be registered")


func test_node_script_loads_without_errors() -> void:
	var __script: GDScript = load(ADDON_DIR.path_join("NotificationScheduler.gd"))
	assert_not_null(__script, "NotificationScheduler.gd must load")
	assert_true(__script.can_instantiate(), "NotificationScheduler.gd must compile")
	assert_eq(__script.get_script_constant_map().get("PLUGIN_SINGLETON_NAME"), PLUGIN_NAME)


func test_editor_plugin_script_loads_without_errors() -> void:
	var __script: GDScript = load(ADDON_DIR.path_join("%s.gd" % PLUGIN_NAME))
	assert_not_null(__script, "%s.gd must load" % PLUGIN_NAME)
	var __constants: Dictionary = __script.get_script_constant_map()
	assert_eq(__constants.get("PLUGIN_NAME"), PLUGIN_NAME)
	assert_true(__constants.get("ANDROID_DEPENDENCIES") is Array, "ANDROID_DEPENDENCIES must be an Array")
	assert_false(str(__constants.get("IOS_PLATFORM_VERSION", "")).is_empty(), "IOS_PLATFORM_VERSION must be set")
	assert_true(__constants.has("AndroidExportPlugin"), "AndroidExportPlugin inner class must exist")
	assert_true(__constants.has("IosExportPlugin"), "IosExportPlugin inner class must exist")


func test_shared_scripts_load_without_errors() -> void:
	for __file in _list_files(SHARED_DIR):
		if __file.get_extension() == "gd":
			assert_not_null(load(__file), "%s must load" % __file)


func test_gmp_menu_is_bundled() -> void:
	for __file in ["plugin.cfg", "GmpMenu.gd", "gmp.json"]:
		assert_true(FileAccess.file_exists(GMP_MENU_DIR.path_join(__file)), "GMP Menu must include %s" % __file)

	var __config: ConfigFile = ConfigFile.new()
	assert_eq(__config.load(GMP_MENU_DIR.path_join("plugin.cfg")), OK, "GMP Menu plugin.cfg must be readable")
	assert_eq(__config.get_value("plugin", "script", ""), "GmpMenu.gd")


func test_gmp_menu_catalog_is_valid() -> void:
	var __catalog: Variant = JSON.parse_string(FileAccess.get_file_as_string(GMP_MENU_DIR.path_join("gmp.json")))
	assert_true(__catalog is Dictionary, "gmp.json must contain a JSON object")
	if __catalog is Dictionary:
		assert_true(__catalog.has("version"), "gmp.json must have a version")
		assert_true(__catalog.size() > 1, "gmp.json must list at least one plugin")


func _list_files(a_dir: String) -> PackedStringArray:
	var __files: PackedStringArray = []
	for __file in DirAccess.get_files_at(a_dir):
		__files.append(a_dir.path_join(__file))
	for __sub_dir in DirAccess.get_directories_at(a_dir):
		__files.append_array(_list_files(a_dir.path_join(__sub_dir)))
	return __files
