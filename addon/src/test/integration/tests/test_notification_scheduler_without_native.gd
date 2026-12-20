#
# Copyright (c) 2026-present Godot Mobile Plugins (https://github.com/godot-mobile-plugins)
#

# Checks how the NotificationScheduler node behaves when the mobile (Android/iOS) part of the plugin is
# missing, as on a desktop build: it must report the missing singleton and fail safely. The tests
# run on a Godot editor build, like a project run from the editor, so the missing singleton is
# reported as a warning; exported builds report it as an error.
extends IntegrationTest

const SINGLETON_NAME: String = "NotificationSchedulerPlugin"
const NOT_INITIALIZED_ERROR: String = "%s singleton not initialized!" % SINGLETON_NAME

var _node: NotificationScheduler


func before_each() -> void:
	_node = NotificationScheduler.new()


func after_each() -> void:
	if is_instance_valid(_node):
		_node.free()
	_node = null


func test_native_singleton_is_not_available() -> void:
	assert_false(Engine.has_singleton(SINGLETON_NAME), "no native plugin is expected in headless desktop Godot")


func test_initialize_warns_about_missing_singleton() -> void:
	tree.root.add_child(_node)
	await wait_frames()
	_node.initialize()
	expect_warning("%s singleton not found on this platform!" % SINGLETON_NAME)


func test_initialize_retries_singleton_lookup() -> void:
	tree.root.add_child(_node)
	await wait_frames()
	_node.initialize()
	_node.initialize()
	expect_warning("%s singleton not found on this platform!" % SINGLETON_NAME, 2)


func test_permission_checks_return_false_without_singleton() -> void:
	assert_false(_node.has_post_notifications_permission(), "post notifications permission must be false")
	assert_false(_node.has_battery_optimizations_permission(), "battery optimizations permission must be false")
	assert_false(_node.has_schedule_exact_alarm_permission(), "schedule exact alarm permission must be false")
	expect_error(NOT_INITIALIZED_ERROR, 3)


func test_get_notification_id_returns_default_without_singleton() -> void:
	assert_eq(_node.get_notification_id(), NotificationScheduler.DEFAULT_NOTIFICATION_ID)
	assert_eq(_node.get_notification_id(42), 42)
	expect_error(NOT_INITIALIZED_ERROR, 2)


func test_scheduling_methods_return_unconfigured_without_singleton() -> void:
	assert_eq(_node.schedule(NotificationData.new()), ERR_UNCONFIGURED, "schedule()")
	assert_eq(_node.cancel(1), ERR_UNCONFIGURED, "cancel()")
	assert_eq(_node.set_badge_count(1), ERR_UNCONFIGURED, "set_badge_count()")
	assert_eq(
		_node.create_notification_channel(NotificationChannel.new()), ERR_UNCONFIGURED, "create_notification_channel()"
	)
	expect_error(NOT_INITIALIZED_ERROR, 4)


func test_permission_requests_return_unconfigured_without_singleton() -> void:
	assert_eq(
		_node.request_post_notifications_permission(), ERR_UNCONFIGURED, "request_post_notifications_permission()"
	)
	assert_eq(
		_node.request_battery_optimizations_permission(), ERR_UNCONFIGURED, "request_battery_optimizations_permission()"
	)
	assert_eq(
		_node.request_schedule_exact_alarm_permission(), ERR_UNCONFIGURED, "request_schedule_exact_alarm_permission()"
	)
	assert_eq(_node.open_app_info_settings(), ERR_UNCONFIGURED, "open_app_info_settings()")
	expect_error(NOT_INITIALIZED_ERROR, 4)


func test_notification_signals_are_declared() -> void:
	for __name in ["notification_opened", "notification_dismissed"]:
		assert_true(_node.has_signal(__name), "%s signal must exist" % __name)
		var __args: Array = _signal_args(__name)
		assert_eq(__args.size(), 1, "%s must have one argument" % __name)
		if __args.size() == 1:
			assert_eq(__args[0].type, TYPE_OBJECT, "%s argument must be a NotificationData" % __name)


func test_initialization_and_permission_signals_are_declared() -> void:
	for __name in [
		"initialization_completed",
		"post_notifications_permission_granted",
		"post_notifications_permission_denied",
		"battery_optimizations_permission_granted",
		"battery_optimizations_permission_denied",
		"schedule_exact_alarm_permission_granted",
		"schedule_exact_alarm_permission_denied",
	]:
		assert_true(_node.has_signal(__name), "%s signal must exist" % __name)


func _signal_args(a_signal_name: String) -> Array:
	for __signal in _node.get_signal_list():
		if __signal.name == a_signal_name:
			return __signal.args
	return []
