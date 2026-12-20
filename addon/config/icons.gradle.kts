//
// Copyright (c) 2024-present Godot Mobile Plugins (https://github.com/godot-mobile-plugins)
//

// Applied with apply(from = …), so build-logic types such as PluginConfig are not on this
// script's classpath. Derive the plugin name the same way PluginConfig does, and read the
// output directory that base-conventions puts on project.extra.
val pluginName: String =
    java.util.Properties()
        .apply { rootProject.file("config/plugin.properties").inputStream().use { load(it) } }
        .getProperty("pluginNodeName") + "Plugin"
val outputDir = project.extra["outputDir"] as String

tasks {
    register<Delete>("cleanIcons") {
        delete("$outputDir/assets/$pluginName")
    }

    register<Delete>("cleanDemoIcons") {
        delete("../demo/assets/$pluginName")
    }

    register<Copy>("copyIcons") {
        description = "Copies the notification icons to the plugin's assets directory"
        dependsOn("cleanIcons")

        from("../android/assets")
        into("$outputDir/assets/$pluginName/android")
    }

    register<Copy>("installIconsToDemo") {
        description = "Copies the notification icons to the plugin's assets directory"
        dependsOn("cleanIcons")

        from("$outputDir/assets/$pluginName/android")
        into("../demo/assets/$pluginName/android")
    }
}

gradle.projectsEvaluated {
    tasks.named("cleanOutput").configure {
        finalizedBy("cleanIcons")
    }

    project(":android").tasks.named("uninstallAndroid").configure {
        finalizedBy(":addon:cleanDemoIcons")
    }

    project(":addon").tasks.named("generateGDScript").configure {
        finalizedBy(":addon:copyIcons")
    }

    project(":android").tasks.named("installToDemoAndroid").configure {
        finalizedBy(":addon:installIconsToDemo")
    }

    // The export plugin copies these icons into the Android build. A plugin package without them
    // builds and exports fine, but crashes when a notification that uses the default icon fires.
    val requiredIcon = "ic_default_notification"
    val pluginAssetsDir = "${project.extra["pluginDir"]}/android/assets/$pluginName/android"

    listOf(
        project(":android").tasks.named("buildAndroidDebug"),
        project(":android").tasks.named("buildAndroidRelease"),
    ).forEach { provider ->
        provider.configure {
            mustRunAfter(":addon:copyIcons")
            doLast {
                val icons = fileTree(pluginAssetsDir) { include("drawable-*/$requiredIcon.*") }.files
                check(icons.isNotEmpty()) {
                    "$requiredIcon was not packaged into $pluginAssetsDir"
                }
            }
        }
    }

    listOf(
        project(":android").tasks.named<Zip>("createAndroidArchive"),
        rootProject.tasks.named<Zip>("createMultiArchive"),
    ).forEach { provider ->
        provider.configure {
            val archive = archiveFile
            doLast {
                val icons =
                    zipTree(archive)
                        .matching { include("res/assets/$pluginName/android/drawable-*/$requiredIcon.*") }
                        .files
                check(icons.isNotEmpty()) {
                    "$requiredIcon is missing from ${archive.get().asFile.name}"
                }
            }
        }
    }
}
