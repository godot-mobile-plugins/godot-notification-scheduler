<div align="center">

![](https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/demo/assets/notification-scheduler-android.png) &nbsp;&nbsp;&nbsp;&nbsp;&nbsp; ![](https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/demo/assets/notification-scheduler-ios.png)

</div>

<div align="center">
	<a href="https://github.com/godot-mobile-plugins/godot-notification-scheduler"><img src="https://img.shields.io/github/stars/godot-mobile-plugins/godot-notification-scheduler?label=Stars&style=plastic" height="32"/></a>
	<img src="https://img.shields.io/github/v/release/godot-mobile-plugins/godot-notification-scheduler?label=Latest%20Release&style=plastic" height="32"/>
	<img src="https://img.shields.io/github/downloads/godot-mobile-plugins/godot-notification-scheduler/latest/total?label=Downloads&style=plastic" height="32" />
	<img src="https://img.shields.io/github/downloads/godot-mobile-plugins/godot-notification-scheduler/total?label=Total%20Downloads&style=plastic" height="32" />
</div>

<br>

<table>
	<tr>
		<td width="99999" align="center">Development of this project is entirely funded by the community. <b><a href="https://github.com/sponsors/cengiz-pz">Consider donating to support!</a></b></td>
	</tr>
</table>

<br>


# <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="24"> Godot Notification Scheduler Plugin

A unified GDScript interface for scheduling **local notifications** on **Android** and **iOS**.

**Features:**
- Schedule local notifications with customizable titles, content, and delays.
- Schedule repeating notifications with intervals.
- Manage notification channels and badges.
- Handle permissions and user interactions via signals.
- Plugin handles system restart allowing scheduled notifications to survive device reboots

## <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="20"> Table of Contents

- [Demo](#demo)
- [Installation](#installation)
- [Usage](#usage)
- [Signals](#signals)
- [Methods](#methods)
- [Error Codes](#error-codes)
- [Classes](#classes)
- [Classes](#classes)
- [Platform-Specific Notes](#platform-specific-notes)
- [Video Tutorials](#video-tutorials)
- [Links](#links)
- [All Plugins](#all-plugins)
- [Credits](#credits)
- [Contributing](#contributing)

---

<a name="demo"></a>

## <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="20"> Demo

Try the **demo app** located in the `demo` directory.

<p align="center">
	<img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/docs/assets/demo_screenshot_android_521.png" width="243">
</p>

<a name="installation"></a>

## <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="20"> Installation
_Before installing this plugin, make sure to uninstall any previous versions of the same plugin._

_If installing both Android and iOS versions of the plugin in the same project, then make sure that both versions use the same addon interface version._

There are 4 ways to install the `NotificationScheduler` plugin into your project:
- Through the GMP Menu (recommended)
- Manually by downloading archives from GitHub
- Through the Godot Asset Store, in Godot 4.7 and later
- Through the Godot Editor's AssetLib, in Godot 4.6 and earlier

### <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="18"> Installing via GMP Menu (recommended)
GMP Menu lists the versions of the plugin with the Godot versions they support, and installs the one you select.

Steps:
- install [GMP Menu](https://github.com/godot-mobile-plugins/gmp-menu) if it isn't in your project yet: download its archive from [GitHub](https://github.com/godot-mobile-plugins/gmp-menu/releases) or the [Godot Asset Store](https://store.godotengine.org/asset/cengiz/gmp-menu), and copy the contents of its `res` folder into your project's root directory
- enable `GMP Menu` via the `Plugins` tab of `Project->Project Settings...` menu, in the Godot Editor, if not enabled
- select `Notification Scheduler Plugin` from `Godot Editor`'s `GMP` menu
- select desired plugin version and archive type (`Android`, `iOS` or `Multi`)
- click `Download` button
- once the download has completed, click `Install` button
- enable `NotificationScheduler` via the `Plugins` tab of `Project->Project Settings...` menu, in the Godot Editor
- for iOS, also enable the plugin in the export settings

### <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="18"> Installing manually
Steps:
- download the Android, iOS or Multi (both platforms) archive of the release from [GitHub](https://github.com/godot-mobile-plugins/godot-notification-scheduler/releases)
- unzip the release archive
- copy the contents of its `res` folder (`addons`, and `ios` in iOS and Multi archives) to your Godot project's root directory, merging them with any existing folders. Older archives have no `res` folder: copy their contents as they are.
- enable the plugin via the `Plugins` tab of `Project->Project Settings...` menu, in the Godot Editor
- for iOS, also enable the plugin in the export settings

### <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="18"> Installing via Godot Asset Store
For Godot 4.7 and later.

Steps:
- search for `Notification Scheduler` in the `Asset Store` tab of the Godot Editor and select the plugin
- select the Android, iOS or Multi version of the release, then click `Download` button
- on the installation dialog...
	- keep `Change Install Folder` setting pointing to your project's root directory
	- keep `Ignore asset root` checkbox checked
	- click `Install` button
- enable the plugin via the `Plugins` tab of `Project->Project Settings...` menu, in the Godot Editor
- for iOS, also enable the plugin in the export settings

You can also download the archive from the plugin's [Asset Store page](https://store.godotengine.org/asset/cengiz/notification-scheduler-plugin) and install it manually.

### <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="18"> Installing via AssetLib
For Godot 4.6 and earlier. AssetLib has v5.2 of the plugin, which supports Godot 4.6: [Android](https://godotengine.org/asset-library/asset/2547), [iOS](https://godotengine.org/asset-library/asset/3186). For other Godot versions, install the plugin via GMP Menu or manually.

Steps:
- search for `Notification Scheduler` in the `AssetLib` tab of the Godot Editor and select the Android or iOS version of the plugin
- click `Download` button
- on the installation dialog...
	- keep `Change Install Folder` setting pointing to your project's root directory
	- keep `Ignore asset root` checkbox checked
	- click `Install` button
- enable the plugin via the `Plugins` tab of `Project->Project Settings...` menu, in the Godot Editor
- for iOS, also enable the plugin in the export settings

### <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="18"> Installing both Android and iOS versions of the plugin in the same project
The `Multi` archive contains both versions. If you install the Android and iOS versions one after the other via the Asset Store or AssetLib, the installer may display a warning that states "_[x number of]_ files conflict with your project and won't be installed." You can ignore this warning since both versions use the same addon code.

<a name="ios-xcframework-names"></a>

> **Note (iOS):** in `ios/plugins/`, the `NotificationSchedulerPlugin.gdip` file refers to `NotificationSchedulerPlugin.xcframework`, but the folder next to it contains `NotificationSchedulerPlugin.debug.xcframework` and `NotificationSchedulerPlugin.release.xcframework`. This is expected: Godot's iOS export picks the `.debug` or `.release` variant automatically, based on the export mode.

<a name="usage"></a>

## <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="20"> Usage

1. Add a **NotificationScheduler** node to your scene.
2. Connect [signals](#signals):
	- `initialization_completed`
	- `notification_opened`
	- `notification_dismissed`
	- `post_notifications_permission_granted`
	- `post_notifications_permission_denied`
3. Initialize the plugin as early as possible, for example in an autoload's `_ready()`. On iOS, a tap that launches the app can still be missed until [#49](https://github.com/godot-mobile-plugins/godot-notification-scheduler/issues/49) is fixed. Until `initialize()` is called, the native plugin is not connected: methods that return an `Error` return `ERR_UNCONFIGURED`, the `has_*()` methods return `false`, and `get_notification_id()` returns its default value:
	```gdscript
	$NotificationScheduler.initialize()
	```
4. Check permission:
	```gdscript
	if not $NotificationScheduler.has_post_notifications_permission():
		$NotificationScheduler.request_post_notifications_permission()
	```
5. To send user to App Info (manual enable):
	```gdscript
	$NotificationScheduler.open_app_info_settings()
	```
6. Create a notification channel:
	```gdscript
	var res = $NotificationScheduler.create_notification_channel(
		 NotificationChannel.new()
			  .set_id("my_channel_id")
			  .set_name("My Channel Name")
			  .set_description("My channel description")
			  .set_importance(NotificationChannel.Importance.DEFAULT))
	```
7. Build & schedule notification:
	```gdscript
	var data = (NotificationData.new()
		.set_id(1)
		.set_channel_id("my_channel_id")
		.set_title("My Title")
		.set_content("My content")
		.set_small_icon_name("ic_custom_icon")
		.set_delay(10))

	var res = $NotificationScheduler.schedule(data)
	```
	Optionally call `.set_big_picture_name("my_big_picture")` to show a large expanded image with the notification on both Android and iOS (see [Platform-Specific Notes](#platform-specific-notes) for how to provide the image).

<a name="signals"></a>

## <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="20"> Signals
- `initialization_completed()`: Emitted when the plugin is initialized.
- `post_notifications_permission_granted(permission_name: String)`: Emitted when notification permission is granted to app.
- `post_notifications_permission_denied(permission_name: String)`: Emitted when notification permission is denied to app.
- `notification_opened(notification_data: NotificationData)`: Emitted when user taps notification. On iOS, it is also emitted when a notification arrives while the app is in the foreground. If the user then taps it, no signal is sent for a one-time notification, while for a repeating one the signal is normally emitted again ([#48](https://github.com/godot-mobile-plugins/godot-notification-scheduler/issues/48)).
- `notification_dismissed(notification_data: NotificationData)`: Emitted when user dismisses notification.

### <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="16"> Android-only Signals
- `battery_optimizations_permission_granted(permission_name: String)`: Emitted when battery optimization exemption permission is granted to app.
- `battery_optimizations_permission_denied(permission_name: String)`: Emitted when battery optimization exemption is denied to app.
- `schedule_exact_alarm_permission_granted(permission_name: String)`: Emitted when permission to schedule exact alarms is granted to app.
- `schedule_exact_alarm_permission_denied(permission_name: String)`: Emitted when permission to schedule exact alarms is denied to app.

<a name="methods"></a>

## <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="20"> Methods
- `initialize()` - initialize plugin; call it as early as possible, for example in an autoload's `_ready()`. On iOS, a tap that launches the app can still be missed until [#49](https://github.com/godot-mobile-plugins/godot-notification-scheduler/issues/49) is fixed
- `create_notification_channel(NotificationChannel)` - create a new notification channel with given data
- `schedule(NotificationData)` - schedule a new notification with given data. If a notification with the same ID is already scheduled, Android replaces it. On iOS, it depends on the already scheduled notification ([#54](https://github.com/godot-mobile-plugins/godot-notification-scheduler/issues/54)): a one-time notification is kept and the new one is ignored, although `schedule()` still returns `OK`, because the check runs after it has returned; a repeating notification is replaced by a new repeating one, while a new one-time notification is added alongside it
- `cancel(id)` – cancel notification with given Id before opened/dismissed
- `get_notification_id(default_value = -1)` – get the ID of the notification that opened the app on Android, or of the last notification that was tapped, dismissed or shown in the foreground on iOS; returns `default_value` when there is none
- `has_post_notifications_permission()` – returns true if app has already been granted permissions to post notifications
- `request_post_notifications_permission()` – request permissions to post notifications from user
- `open_app_info_settings()` - open the system settings screen for app

### <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="16"> Android-only Methods
- `has_battery_optimizations_permission()` – returns true if app has already been granted permissions to ignore battery optimizations
- `request_battery_optimizations_permission()` – request permissions to ignore battery optimizations from user
- `has_schedule_exact_alarm_permission()` – returns true if app has already been granted permission to schedule exact alarms
- `request_schedule_exact_alarm_permission()` – request permission to schedule exact alarms from user

### <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="16"> iOS-only Methods
- `set_badge_count(count)` – show/hide app icon badge with count (on Android, use `NotificationData`'s `set_badge_count()` method)

<a name="error-codes"></a>

## <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="20"> Error Codes

| Constant                | Value | Description                                                           |
|-------------------------|-------|-----------------------------------------------------------------------|
| `ERR_ALREADY_EXISTS`    | `32`  | Channel ID already exists                                             |
| `ERR_INVALID_DATA`      | `30`  | Invalid notification/channel data                                     |
| `ERR_INVALID_PARAMETER` | `31`  | Invalid parameter (e.g. iOS `schedule()` interval below 60 seconds)  |
| `ERR_UNAUTHORIZED`      | `4`   | Missing permission (e.g. Android 13+ `schedule()` without notification permission) |
| `ERR_UNAVAILABLE`       | `2`   | Not supported on current platform                                     |
| `ERR_UNCONFIGURED`      | `3`   | Plugin not initialized                                                |
| `FAILED`                | `1`   | Operation failed (e.g. iOS `cancel()` with an unknown ID, or Android battery-optimizations settings that cannot be opened)             |
| `OK`                    | `0`   | Success                                                               |

<a name="classes"></a>

## <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="20"> Classes

### <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="16"> NotificationChannel
- Encapsulates data that defines the notification channel.
- Properties: `id`, `name`, `description`, `importance`, `badge_enabled`

### <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="16"> NotificationData
- Encapsulates data that defines the notification.
- Properties: `notification_id`, `channel_id`, `title`, `content`, `small_icon_name`, `large_icon_name`, `big_picture_name`, `delay`, `deeplink`, `interval`, `badge_count`, `custom_data`
- Note: `small_icon_name` and `large_icon_name` are only used on Android.
- Note: `big_picture_name` is supported on **both** Android and iOS — see [Platform-Specific Notes](#platform-specific-notes) for how to provide the image on each platform.

### <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="16"> CustomData
- Encapsulates extra data to be sent and received along with other notification data.
- Allows setting of any number of `bool`, `int`, `float`, or `String` properties.

<a name="platform-specific-notes"></a>

## <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="20"> Platform-Specific Notes

### <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="16"> Android
- **Default icon:** `ic_default_notification` in `res://assets/NotificationSchedulerPlugin/android`
- **Custom icon:**
	1. Generate via Android Studio → **Image Asset Studio** → **Notification Icons**
	2. Copy generated drawables into `res://assets/NotificationSchedulerPlugin/android`
	3. Use `set_small_icon_name("icon_name")`
- **Big picture image:**
	1. Add an image (e.g. `my_big_picture.png`) to `res://assets/NotificationSchedulerPlugin/android/drawable-xxhdpi`
	2. Use `set_big_picture_name("my_big_picture")`
	3. Displayed via `NotificationCompat.BigPictureStyle` when the notification is expanded
- **App Optimization:**
	- Check app optimization settings
	- If app settings are set to `Optimized` or `Restricted`, notifications may not be delivered when app is not running
- **MIUI:**
	- `request_battery_optimizations_permission()` may not work reliably on Xiaomi devices to fully exempt an app from **MIUI**'s custom battery management features.
- **App Optimization and Exact Alarm:**
	- The plugin will schedule an exact alarm to deliver the notification if the `SCHEDULE_EXACT_ALARM` permission has been granted, else the plugin will fall back to non-exact scheduling.
	- Obtaining the `IGNORE_BATTERY_OPTIMIZATIONS` permission will also allow scheduling of exact alarms - additionally requesting `SCHEDULE_EXACT_ALARM` permission is not necessary.
- **Troubleshooting:**
	- Logs: `adb logcat | grep 'godot'` (Linux), `adb.exe logcat | select-string "godot"` (Windows)
	- No small icon error: ensure icons exist in assets directory.
	- Battery restrictions: check **Settings → Apps → Your App → Battery**.

### <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="16"> iOS
- Set notification icons in **Project → Export → iOS**.
- **Big picture image:**
	- Use `set_big_picture_name("my_big_picture")` to attach a `.png`/`.jpg`/`.jpeg` image that's shown as an expanded preview, via `UNNotificationAttachment`.
	- The image must be bundled with the exported app so it can be found via `NSBundle.mainBundle`. The easiest way to have your big pictures bundled is to place the image files inside the `res://assets/NotificationSchedulerPlugin/ios` directory of your Godot project before exporting to iOS.
	- Apple limits image attachments to roughly 10 MB. If the image is missing or too large, it's skipped (with a warning in the logs) and the notification is still delivered without it.
- System limits:
	- Max pending notifications: 64 in total; a single repeating notification uses all 64 pending-notification slots
	- Min interval: 60 seconds
- View XCode logs while running the game for troubleshooting.
- See [Godot iOS Export Troubleshooting](https://docs.godotengine.org/en/stable/tutorials/export/exporting_for_ios.html#troubleshooting).

<a name="video-tutorials"></a>

# <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="24"> Video Tutorials

## **Notification Scheduler Plugin on Android** -- _by [Code Artist](https://www.youtube.com/@codeartist1687)_
[![Notification Scheduler Plugin on Android](https://img.youtube.com/vi/QKN5enW2640/0.jpg)](https://youtu.be/QKN5enW2640)

<br>

<a name="links"></a>

# <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="20"> Links

- [AssetLib Entry Android](https://godotengine.org/asset-library/asset/2547)
- [AssetLib Entry iOS](https://godotengine.org/asset-library/asset/3186)

<br>

<a name="all-plugins"></a>

# <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="24"> All Plugins

| ✦ | Plugin | Android | iOS | Latest Release | Downloads | Stars |
| :--- | :--- | :---: | :---: | :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-admob/main/addon/src/main/icon.png" width="20"> | [Admob](https://github.com/godot-mobile-plugins/godot-admob) | ✅ | ✅ | <a href="https://github.com/godot-mobile-plugins/godot-admob/releases"><img src="https://img.shields.io/github/release-date/godot-mobile-plugins/godot-admob?label=%20" /><img src="https://img.shields.io/github/v/release/godot-mobile-plugins/godot-admob?label=%20" hspace="4" /></a> | <a href="#"><img src="https://img.shields.io/github/downloads/godot-mobile-plugins/godot-admob/latest/total?label=latest" /><img src="https://img.shields.io/github/downloads/godot-mobile-plugins/godot-admob/total?label=total" hspace="4" /></a> | <a href="https://github.com/godot-mobile-plugins/godot-admob/stargazers"><img src="https://img.shields.io/github/stars/godot-mobile-plugins/godot-admob?style=plastic&label=%20" /></a> |
| <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-connection-state/main/addon/src/main/icon.png" width="20"> | [Connection State](https://github.com/godot-mobile-plugins/godot-connection-state) | ✅ | ✅ | <a href="https://github.com/godot-mobile-plugins/godot-connection-state/releases"><img src="https://img.shields.io/github/release-date/godot-mobile-plugins/godot-connection-state?label=%20" /><img src="https://img.shields.io/github/v/release/godot-mobile-plugins/godot-connection-state?label=%20" hspace="4" /></a> | <a href="#"><img src="https://img.shields.io/github/downloads/godot-mobile-plugins/godot-connection-state/latest/total?label=latest" /><img src="https://img.shields.io/github/downloads/godot-mobile-plugins/godot-connection-state/total?label=total" hspace="4" /></a> | <a href="https://github.com/godot-mobile-plugins/godot-connection-state/stargazers"><img src="https://img.shields.io/github/stars/godot-mobile-plugins/godot-connection-state?style=plastic&label=%20" /></a> |
| <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-deeplink/main/addon/src/main/icon.png" width="20"> | [Deeplink](https://github.com/godot-mobile-plugins/godot-deeplink) | ✅ | ✅ | <a href="https://github.com/godot-mobile-plugins/godot-deeplink/releases"><img src="https://img.shields.io/github/release-date/godot-mobile-plugins/godot-deeplink?label=%20" /><img src="https://img.shields.io/github/v/release/godot-mobile-plugins/godot-deeplink?label=%20" hspace="4" /></a> | <a href="#"><img src="https://img.shields.io/github/downloads/godot-mobile-plugins/godot-deeplink/latest/total?label=latest" /><img src="https://img.shields.io/github/downloads/godot-mobile-plugins/godot-deeplink/total?label=total" hspace="4" /></a> | <a href="https://github.com/godot-mobile-plugins/godot-deeplink/stargazers"><img src="https://img.shields.io/github/stars/godot-mobile-plugins/godot-deeplink?style=plastic&label=%20" /></a> |
| <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-firebase/main/addon/src/main/icon.png" width="20"> | [Firebase](https://github.com/godot-mobile-plugins/godot-firebase) | ✅ | ✅ | <a href="https://github.com/godot-mobile-plugins/godot-firebase/releases"><img src="https://img.shields.io/github/release-date/godot-mobile-plugins/godot-firebase?label=%20" /><img src="https://img.shields.io/github/v/release/godot-mobile-plugins/godot-firebase?label=%20" hspace="4" /></a> | <a href="#"><img src="https://img.shields.io/github/downloads/godot-mobile-plugins/godot-firebase/latest/total?label=latest" /><img src="https://img.shields.io/github/downloads/godot-mobile-plugins/godot-firebase/total?label=total" hspace="4" /></a> | <a href="https://github.com/godot-mobile-plugins/godot-firebase/stargazers"><img src="https://img.shields.io/github/stars/godot-mobile-plugins/godot-firebase?style=plastic&label=%20" /></a> |
| <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-inapp-review/main/addon/src/main/icon.png" width="20"> | [In-App Review](https://github.com/godot-mobile-plugins/godot-inapp-review) | ✅ | ✅ | <a href="https://github.com/godot-mobile-plugins/godot-inapp-review/releases"><img src="https://img.shields.io/github/release-date/godot-mobile-plugins/godot-inapp-review?label=%20" /><img src="https://img.shields.io/github/v/release/godot-mobile-plugins/godot-inapp-review?label=%20" hspace="4" /></a> | <a href="#"><img src="https://img.shields.io/github/downloads/godot-mobile-plugins/godot-inapp-review/latest/total?label=latest" /><img src="https://img.shields.io/github/downloads/godot-mobile-plugins/godot-inapp-review/total?label=total" hspace="4" /></a> | <a href="https://github.com/godot-mobile-plugins/godot-inapp-review/stargazers"><img src="https://img.shields.io/github/stars/godot-mobile-plugins/godot-inapp-review?style=plastic&label=%20" /></a> |
| <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-native-camera/main/addon/src/main/icon.png" width="20"> | [Native Camera](https://github.com/godot-mobile-plugins/godot-native-camera) | ✅ | ✅ | <a href="https://github.com/godot-mobile-plugins/godot-native-camera/releases"><img src="https://img.shields.io/github/release-date/godot-mobile-plugins/godot-native-camera?label=%20" /><img src="https://img.shields.io/github/v/release/godot-mobile-plugins/godot-native-camera?label=%20" hspace="4" /></a> | <a href="#"><img src="https://img.shields.io/github/downloads/godot-mobile-plugins/godot-native-camera/latest/total?label=latest" /><img src="https://img.shields.io/github/downloads/godot-mobile-plugins/godot-native-camera/total?label=total" hspace="4" /></a> | <a href="https://github.com/godot-mobile-plugins/godot-native-camera/stargazers"><img src="https://img.shields.io/github/stars/godot-mobile-plugins/godot-native-camera?style=plastic&label=%20" /></a> |
| <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="20"> | [Notification Scheduler](https://github.com/godot-mobile-plugins/godot-notification-scheduler) | ✅ | ✅ | <a href="https://github.com/godot-mobile-plugins/godot-notification-scheduler/releases"><img src="https://img.shields.io/github/release-date/godot-mobile-plugins/godot-notification-scheduler?label=%20" /><img src="https://img.shields.io/github/v/release/godot-mobile-plugins/godot-notification-scheduler?label=%20" hspace="4" /></a> | <a href="#"><img src="https://img.shields.io/github/downloads/godot-mobile-plugins/godot-notification-scheduler/latest/total?label=latest" /><img src="https://img.shields.io/github/downloads/godot-mobile-plugins/godot-notification-scheduler/total?label=total" hspace="4" /></a> | <a href="https://github.com/godot-mobile-plugins/godot-notification-scheduler/stargazers"><img src="https://img.shields.io/github/stars/godot-mobile-plugins/godot-notification-scheduler?style=plastic&label=%20" /></a> |
| <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-oauth2/main/addon/src/main/icon.png" width="20"> | [OAuth 2.0](https://github.com/godot-mobile-plugins/godot-oauth2) | ✅ | ✅ | <a href="https://github.com/godot-mobile-plugins/godot-oauth2/releases"><img src="https://img.shields.io/github/release-date/godot-mobile-plugins/godot-oauth2?label=%20" /><img src="https://img.shields.io/github/v/release/godot-mobile-plugins/godot-oauth2?label=%20" hspace="4" /></a> | <a href="#"><img src="https://img.shields.io/github/downloads/godot-mobile-plugins/godot-oauth2/latest/total?label=latest" /><img src="https://img.shields.io/github/downloads/godot-mobile-plugins/godot-oauth2/total?label=total" hspace="4" /></a> | <a href="https://github.com/godot-mobile-plugins/godot-oauth2/stargazers"><img src="https://img.shields.io/github/stars/godot-mobile-plugins/godot-oauth2?style=plastic&label=%20" /></a> |
| <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-qr/main/addon/src/main/icon.png" width="20"> | [QR](https://github.com/godot-mobile-plugins/godot-qr) | ✅ | ✅ | <a href="https://github.com/godot-mobile-plugins/godot-qr/releases"><img src="https://img.shields.io/github/release-date/godot-mobile-plugins/godot-qr?label=%20" /><img src="https://img.shields.io/github/v/release/godot-mobile-plugins/godot-qr?label=%20" hspace="4" /></a> | <a href="#"><img src="https://img.shields.io/github/downloads/godot-mobile-plugins/godot-qr/latest/total?label=latest" /><img src="https://img.shields.io/github/downloads/godot-mobile-plugins/godot-qr/total?label=total" hspace="4" /></a> | <a href="https://github.com/godot-mobile-plugins/godot-qr/stargazers"><img src="https://img.shields.io/github/stars/godot-mobile-plugins/godot-qr?style=plastic&label=%20" /></a> |
| <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-share/main/addon/src/main/icon.png" width="20"> | [Share](https://github.com/godot-mobile-plugins/godot-share) | ✅ | ✅ | <a href="https://github.com/godot-mobile-plugins/godot-share/releases"><img src="https://img.shields.io/github/release-date/godot-mobile-plugins/godot-share?label=%20" /><img src="https://img.shields.io/github/v/release/godot-mobile-plugins/godot-share?label=%20" hspace="4" /></a> | <a href="#"><img src="https://img.shields.io/github/downloads/godot-mobile-plugins/godot-share/latest/total?label=latest" /><img src="https://img.shields.io/github/downloads/godot-mobile-plugins/godot-share/total?label=total" hspace="4" /></a> | <a href="https://github.com/godot-mobile-plugins/godot-share/stargazers"><img src="https://img.shields.io/github/stars/godot-mobile-plugins/godot-share?style=plastic&label=%20" /></a> |
| <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-vision/main/addon/src/main/icon.png" width="20"> | [Vision](https://github.com/godot-mobile-plugins/godot-vision) | ✅ | ✅ | <a href="https://github.com/godot-mobile-plugins/godot-vision/releases"><img src="https://img.shields.io/github/release-date/godot-mobile-plugins/godot-vision?label=%20" /><img src="https://img.shields.io/github/v/release/godot-mobile-plugins/godot-vision?label=%20" hspace="4" /></a> | <a href="#"><img src="https://img.shields.io/github/downloads/godot-mobile-plugins/godot-vision/latest/total?label=latest" /><img src="https://img.shields.io/github/downloads/godot-mobile-plugins/godot-vision/total?label=total" hspace="4" /></a> | <a href="https://github.com/godot-mobile-plugins/godot-vision/stargazers"><img src="https://img.shields.io/github/stars/godot-mobile-plugins/godot-vision?style=plastic&label=%20" /></a> |

<br>

<a name="credits"></a>

# <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="24"> Credits

Developed by [Cengiz](https://github.com/cengiz-pz)

Based on [Godot Mobile Plugin Template v9](https://github.com/godot-mobile-plugins/godot-plugin-template/tree/v9)

Original repository: [Godot Notification Scheduler](https://github.com/godot-mobile-plugins/godot-notification-scheduler)

<br>

<a name="contributing"></a>

# <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="24"> Contributing

Contributions are welcome. Please see the [contributing guide](https://github.com/godot-mobile-plugins/godot-notification-scheduler?tab=contributing-ov-file) in the repository for details.

<br>

# 💖 Support the Project

If this plugin has helped you, consider supporting its development! Every bit of support helps keep the plugin updated and bug-free.

| ✦ | Ways to Help | How to do it |
| :--- | :--- | :--- |
|✨⭐| **Spread the Word** | [Star this repo](https://github.com/godot-mobile-plugins/godot-notification-scheduler/stargazers) to help others find it. |
|💡✨| **Give Feedback** | [Open an issue](https://github.com/godot-mobile-plugins/godot-notification-scheduler/issues) or [suggest a feature](https://github.com/godot-mobile-plugins/godot-notification-scheduler/issues/new). |
|🧩| **Contribute** | [Submit a PR](https://github.com/godot-mobile-plugins/godot-notification-scheduler?tab=contributing-ov-file) to help improve the codebase. |
|❤️| **Buy a Coffee** | Support the maintainers on GitHub Sponsors or other platforms. |

<br>

## ⭐ Star History

[![Star History Chart](https://api.star-history.com/svg?repos=godot-mobile-plugins/godot-notification-scheduler&type=date&theme=dark&legend=top-left)](https://www.star-history.com/?repos=godot-mobile-plugins%2Fgodot-notification-scheduler&type=date&theme=dark&legend=top-left)
