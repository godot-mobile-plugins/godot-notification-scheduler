//
// © 2024-present https://github.com/cengiz-pz
//

#import "notification_scheduler_plugin_bootstrap.h"
#import "core/config/engine.h"
#import "notification_scheduler_plugin.h"
#import <Foundation/Foundation.h>

// Hooking the iOS application delegate (Godot 4.8+):
// Plugins that need UIApplicationDelegate / UIWindowSceneDelegate callbacks register a
// service object with the engine's delegate. On Godot 4.8 the header and class were
// renamed; include "drivers/apple_embedded/godot_app_delegate_apple_embedded.h" and
// call [GDTAppDelegate addService:myService] (4.7 used "godot_app_delegate.h" and
// GDTApplicationDelegate). Register the service from the init function below.

NotificationSchedulerPlugin *notification_scheduler_plugin;

void notification_scheduler_plugin_init() {
	NSLog(@"NotificationSchedulerPlugin: Initializing plugin at timestamp: %f", [[NSDate date] timeIntervalSince1970]);
	notification_scheduler_plugin = memnew(NotificationSchedulerPlugin);
	Engine::get_singleton()->add_singleton(
			Engine::Singleton("NotificationSchedulerPlugin", notification_scheduler_plugin));
	NSLog(@"NotificationSchedulerPlugin: Singleton registered");
}

void notification_scheduler_plugin_deinit() {
	NSLog(@"NotificationSchedulerPlugin: Deinitializing plugin");
	if (notification_scheduler_plugin) {
		memdelete(notification_scheduler_plugin);
		notification_scheduler_plugin = nullptr;
	}
}
