![Android CI](https://github.com/godot-mobile-plugins/godot-notification-scheduler/actions/workflows/android-ci.yml/badge.svg)
![iOS CI](https://github.com/godot-mobile-plugins/godot-notification-scheduler/actions/workflows/ios-ci.yml/badge.svg)

# <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="28"> Contributing

Thank you for your interest in contributing to the Godot NotificationScheduler Plugin! This guide will help you understand the project structure, build processes, and development workflows.

---

## <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="24"> Table of Contents

- [Project Structure](#-project-structure)
- [Prerequisites](#-prerequisites)
- [Configuration](#-configuration)
- [Development Workflow](#-development-workflow)
- [Building](#-building)
- [Testing](#-testing)
- [Creating Releases](#-creating-releases)
- [Installation](#-installation)
- [Troubleshooting](#-troubleshooting)
- [Contributing Guidelines](#-contributing-guidelines)

---

## <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="24"> Project structure

```text
.
├-- addon/                                 # GDScript interface module
│   ├-- addon-build.gradle.kts               # Gradle build configuration for addon module
│   ├-- ?.gradle.kts                         # Any extra addon-specific Gradle configuration (configured in
│   │                                        # addon/config/addon-build.properties) for the plugin goes here
│   ├-- build/
│   │   ├-- output/                          # Generated GDScript code
│   │   ├-- integration-test/project/        # Assembled headless Godot test project (generated)
│   │   └-- test-results/integrationTest/    # Integration test JUnit XML results
│   │
│   ├-- config/
│   │   └-- addon-build.properties           # Gradle build customization for addon module
│   │
│   ├-- godot-editor/                        # Downloaded Godot editor for integration tests (gitignored;
│   │                                        # default location; configurable via local.properties)
│   │
│   └-- src/
│       ├-- main                             # Main GDScript templates
│       ├-- shared                           # GDScript templates in common with other plugins, if any
│       └-- test/integration/                # Headless Godot integration tests (runner + test suites)
│
├-- android/                               # Android platform module
│   ├-- android-build.gradle.kts             # Android build configuration
│   ├-- ?.gradle.kts                         # Any extra Android-specific Gradle configuration (configured in
│   │                                        # android/config/android-build.properties) for the plugin goes here
│   │
│   ├-- build/
│   │   └-- outputs/                         # Generated Android AAR files
│   │
│   ├-- config/
│   │   └-- android-build.properties         # Gradle build customization for android module
│   │
│   ├-- libs/                                # Godot library for Android (default location; configurable via local.properties)
│   └-- src/
│       ├-- main                             # Android source code
│       └-- test                             # Android test code
│
├-- common/                                # Gradle root - shared build configuration
│   ├-- build.gradle.kts                     # Root build configuration
│   ├-- ?.gradle.kts                         # Any extra Gradle configuration (configured in
│   │                                        # common/config/build.properties) for the plugin goes here
│   │
│   ├-- gradle.properties                    # Gradle properties
│   ├-- local.properties                     # Local machine config (gitignored)
│   ├-- settings.gradle.kts                  # Gradle settings
│   ├-- build/
│   │   ├-- archive/                         # Generated archives
│   │   ├-- plugin/                          # Built plugin files
│   │   └-- reports/                         # Build reports
│   │
│   ├-- build-logic/                       # Convention plugin (precompiled script plugins)
│   │   ├-- build.gradle.kts
│   │   ├-- settings.gradle.kts
│   │   └-- src/main/java/
│   │       ├-- base-conventions.gradle.kts  # Core convention plugin - applied by every module
│   │       ├-- BuildConfig.kt               # Reads build.properties + per-module *-build.properties
│   │       ├-- GodotConfig.kt               # Reads godot.properties
│   │       ├-- GodotEditor.kt               # Godot editor download URL + host platform (integration tests)
│   │       ├-- IosConfig.kt                 # Reads ios/config/ios.properties
│   │       ├-- JUnitResults.kt              # Reads JUnit XML results (Android unit + integration tests)
│   │       ├-- PluginConfig.kt              # Reads plugin.properties
│   │       ├-- ProjectExtensions.kt         # loadPluginConfig(), loadGodotConfig(), loadIosConfig(), loadBuildConfig()
│   │       ├-- SpmDependency.kt             # Data class for spm_dependencies.json entries
│   │       └-- TestReporting.kt             # Shared TEST RESULTS / CODE COVERAGE console tables
│   │
│   ├-- config/
│   │   ├-- build.properties                 # Build-related property configuration & customization
│   │   ├-- godot.properties                 # Godot version configuration
│   │   └-- plugin.properties                # Plugin configuration
│   │
│   └-- gradle/                              # Gradle wrapper and version catalogs
│       └-- libs.versions.toml               # Dependencies and versions
│
├-- demo/                                  # Demo application
│   ├-- addons/                              # Installed plugin files
│   ├-- ios/                                 # iOS-specific demo files
│   └-- *.gd                                 # Demo app scripts
│
├-- ios/                                   # iOS platform module
│   ├-- ios-build.gradle.kts                 # iOS build configuration
│   ├-- ?.gradle.kts                         # Any extra iOS-specific Gradle configuration (configured in
│   │                                        # ios/config/ios-build.properties) for the plugin goes here
│   │
│   ├-- src/                                 # iOS platform code
│   ├-- test/                                # iOS test code
│   ├-- plugin.xcodeproj/                    # Xcode project
│   ├-- build/                               # iOS build outputs
│   │
│   ├-- config/
│   │   ├-- ios.properties                   # iOS configuration
│   │   ├-- ios-build.properties             # Gradle build customization for ios module
│   │   ├-- spm_dependencies.json            # SPM dependency configuration (main plugin target)
│   │   ├-- spm_test_dependencies.json       # Optional: SPM dependency configuration (test target only)
│   │   └-- *.gdip                           # Godot iOS plugin config
│   │
│   └-- godot/                               # Downloaded Godot source (default location; configurable via local.properties)
│
├-- script/                                # Build and utility scripts
│   ├-- build.sh                             # Main build script
│   ├-- build_android.sh                     # Android build script
│   ├-- build_ios.sh                         # iOS build script
│   ├-- install.sh                           # Plugin installation script
│   ├-- run_gradle_task.sh                   # Gradle task runner
│   ├-- get_config_property.sh               # Configuration reader
│   └-- spm_manager.rb                       # Ruby script for managing SPM dependencies in Xcode project
│
├-- docs/                                  # Documentation
│
└-- release/                               # Final release archives
```

---

## <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="24"> Build System Architecture

The build system is centred on a **convention plugin** living in `common/build-logic/`. This is an [included build](https://docs.gradle.org/current/userguide/composite_builds.html) whose compiled output is available on the classpath of every module build script that declares `plugins { id("base-conventions") }`.

### Config Data Classes

All plugin, Godot, iOS, and build settings are loaded once into typed immutable data classes. Project build scripts access them through `Project` extension functions - the same call pattern used throughout the Kotlin ecosystem:

| Extension function   | Data class    | Source file                                    |
|----------------------|---------------|------------------------------------------------|
| `loadPluginConfig()` | `PluginConfig` | `common/config/plugin.properties`             |
| `loadGodotConfig()`  | `GodotConfig`  | `common/config/godot.properties`              |
| `loadIosConfig()`    | `IosConfig`    | `ios/config/ios.properties` + `ios/config/spm_dependencies.json` |
| `loadBuildConfig()`  | `BuildConfig`  | `common/config/build.properties` + all four `*-build.properties` |

Usage in any module build script:

```kotlin
plugins { id("base-conventions") }

val pluginConfig = loadPluginConfig()
val godotConfig  = loadGodotConfig()
val iosConfig    = loadIosConfig()

println(pluginConfig.pluginName)        // "*Plugin"
println(godotConfig.godotAarUrl)        // full GitHub download URL
println(iosConfig.frameworks)           // List<String> - already parsed
```

### `base-conventions` Convention Plugin

Applying `id("base-conventions")` in a module build script:

1. Loads all four config data classes.
2. Bridges every scalar config value onto `project.extra` (for compatibility with `apply(from = …)` scripts that cannot reference build-logic types directly).
3. Sets shared directory-layout extras (`pluginDir`, `repositoryRootDir`, `archiveDir`, `demoDir`).
4. Applies the per-module user-defined extra properties and extra Gradle scripts from `BuildConfig`, scoped by `project.path` - so `:android` only receives `BuildConfig.androidExtraProperties` / `androidExtraGradle`, `:ios` only receives the iOS equivalents, and so on.

### `IosConfig` List Fields

The `frameworks`, `embeddedFrameworks`, and `linkerFlags` fields on `IosConfig` are `List<String>`. The comma-separated values in `ios/config/ios.properties` are split and trimmed at load time, so consumers never need to parse delimiters:

```kotlin
val iosConfig = loadIosConfig()
iosConfig.frameworks         // ["Foundation.framework", "Network.framework"]
iosConfig.embeddedFrameworks // [] when empty
iosConfig.linkerFlags        // ["-ObjC"]
```

### `IosConfig` SPM Dependencies

`IosConfig` also exposes a `spmDependencies: List<SpmDependency>` field, decoded at load time from `ios/config/spm_dependencies.json`. Each `SpmDependency` entry carries three fields:

| Field      | Type           | Description                                      |
|------------|----------------|--------------------------------------------------|
| `url`      | `String`       | Git repository URL of the Swift package          |
| `version`  | `String`       | Minimum version requirement                      |
| `products` | `List<String>` | SPM product names to link against                |

```kotlin
val iosConfig = loadIosConfig()
iosConfig.spmDependencies   // [SpmDependency(url="https://...", version="1.2.3", products=["ProductA"])]
```

`base-conventions` bridges this list onto `project.extra["iosSpmDependencies"]` so it is accessible from any task lambda that cannot reference `IosConfig` by type directly.

The `addon-build.gradle.kts` `generateGDScript` and `generateSharedGDScript` tasks expose the list via the `@spmDependencies@` token. Each dependency is rendered as a GDScript dictionary literal using [StringName](https://docs.godotengine.org/en/stable/classes/class_stringname.html) key syntax (`&"key"`), and multiple entries are joined with `, ` — without outer brackets, because they are supplied by the surrounding GDScript constant:

```gdscript
# Template source:
const SPM_DEPENDENCIES: Array = [ @spmDependencies@ ]

# After token replacement (two dependencies):
const SPM_DEPENDENCIES: Array = [ {&"url": "https://github.com/owner/repo", &"version": "1.2.3", &"products": ["ProductA", "ProductB"]}, {&"url": "https://github.com/other/pkg", &"version": "2.0.0", &"products": ["ProductC"]} ]
```

> **Note:** `IosConfig.spmDependencies` only reflects `ios/config/spm_dependencies.json` (the **main plugin target**'s dependencies). The optional `ios/config/spm_test_dependencies.json` file (test-target-only SPM dependencies) is read directly by the iOS build's Gradle tasks at execution time and is **not** part of `IosConfig` or the `@spmDependencies@` token — see [SPM Dependencies](#-ios-configuration) below.

---

## <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="24"> Prerequisites

### General Requirements
- **Git** - For version control
- **Bash** - For running build scripts (macOS/Linux native, Windows via WSL or Git Bash)

### Android Development
- **Java Development Kit (JDK)** - Version 17 or higher
- **Android SDK** - With the following components:
  - Android SDK Platform Tools
  - Android SDK Build Tools (version specified in gradle)
  - Android SDK Platform (API level specified in gradle)
  - Android NDK (if building native code)

Your Android SDK directory should contain:

```text
android-sdk/
├-- build-tools/
├-- cmdline-tools/
├-- licenses/
├-- ndk/
├-- platform-tools/
├-- platforms/
└-- tools/
```

- Create `local.properties` file inside `./common` directory that locates the Android SDK installation directory

Sample `local.properties` on Windows:
```properties
sdk.dir=C\:\\Users\\YourUsername\\AppData\\Local\\Android\\Sdk
```

Sample `local.properties` on Unix-like command-line:
```properties
sdk.dir=/usr/lib/android-sdk
```

Optionally, set `godot.dir` to use a Godot source tree at a custom location instead of the default `ios/godot/`:
```properties
godot.dir=/path/to/your/shared/godot
```

### iOS Development (macOS only)
- **Xcode** - Latest stable version recommended
- **Xcode Command Line Tools** - Install via: `xcode-select --install`
- **Ruby** - Required for SPM dependency management via `spm_manager.rb` (macOS system Ruby is sufficient)
- **xcodeproj gem** - Installed automatically by the build system if missing, or manually via: `gem install xcodeproj --user-install`

### Developer Tools (Optional - required for format checking)

These tools are needed when running `checkFormat` or `applyFormat` tasks:

- **ktlint** - Kotlin/KTS formatter: `brew install ktlint`
- **shellcheck** - Shell script linter: `brew install shellcheck`
- **editorconfig-checker** - EditorConfig compliance: `brew install editorconfig-checker`
- **clang-format** - ObjC/C++ formatter: `brew install clang-format` (iOS only)
- **swiftlint** - Swift linter/formatter: `brew install swiftlint` (iOS only)
- **gdformat** - GDScript formatter: install via the Godot toolchain
- **rubocop** - Ruby linter/formatter: `gem install rubocop` (also used to lint `script/spm_manager.rb`)

### Verifying Prerequisites

```bash
# Check Java version
java -version

# macOS/iOS only
xcodebuild -version
scons --version
```

---

## <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="24"> Configuration

The build files are largely static and shared across all GMP plugins. Any plugin-specific build customization is handled through the following configuration files:

```text
.
├-- addon/
│   ├-- ?.gradle.kts                       # Any extra addon-specific Gradle configuration (configured in
│   │                                      # addon/config/addon-build.properties) for the plugin goes here
│   └-- config/
│       └-- addon-build.properties         # Gradle build customization for addon module
│
├-- android/
│   ├-- android-build.gradle.kts           # Android build configuration
│   ├-- ?.gradle.kts                       # Any extra Android-specific Gradle configuration (configured in
│   │                                      # android/config/android-build.properties) for the plugin goes here
│   └-- config/
│       └-- android-build.properties       # Gradle build customization for android module
│
├-- common/
│   ├-- config/
│   │   ├-- build.properties               # Build-related property configuration & customization
│   │   ├-- godot.properties               # Godot version configuration
│   │   └-- plugin.properties              # Plugin configuration
│   │
│   └-- gradle/
│       └-- libs.versions.toml             # Android dependencies and versions
│
└-- ios/
    └-- config/
        ├-- ios.properties                 # iOS configuration
        ├-- ios-build.properties           # Gradle build customization for ios module
        ├-- spm_dependencies.json          # SPM dependency configuration (main plugin target)
        └-- spm_test_dependencies.json     # Optional: SPM dependency configuration (test target only)
```

### <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="20"> Common Configuration

The `common/config/config.properties` file contains core plugin settings:

```properties
# Plugin identification
pluginNodeName=...                # Name of the plugin node in Godot
pluginModuleName=...              # Module name for native code
pluginVersion=1.0                 # Plugin version

# Godot configuration
godotVersion=4.8                  # Target Godot version
godotReleaseType=stable           # Release type: stable, dev6, beta3, rc1, etc.

# Extra properties configured in the following format
extra.anotherProperty=property value

# Extra Gradle scripts applied to the root project only
root.gradle.another=another.gradle.kts

# Run the headless Godot integration tests (default: false when absent)
integrationTests.enabled=true

# GMP Menu release bundled into addons/GMPShared/menu/ (empty: no menu)
gmpMenuVersion=2.0
```

**Key Properties:**
- `pluginNodeName` - The name of the main plugin node used in Godot
- `pluginVersion` - Semantic version for releases
- `godotVersion` - Must match your target Godot version
- `godotReleaseType` - Determines which Godot binary to download
- `gmpMenuVersion` - [GMP Menu](https://github.com/godot-mobile-plugins/gmp-menu) release bundled with the addon (see [GMP Menu](#gmp-menu))

#### GMP Menu

Every plugin ships the GMP Menu editor plugin in `addons/GMPShared/menu/`. It is not part of this repository: the `downloadGmpMenu` task downloads `GmpMenu-v<gmpMenuVersion>.zip` from the [gmp-menu releases](https://github.com/godot-mobile-plugins/gmp-menu/releases), and `installGmpMenu` extracts it into the addon output whenever the GDScript is generated. The release includes `gmp.json`, the plugin catalog the menu shows when the Godot editor is offline.

To update the menu, change `gmpMenuVersion` in `common/config/build.properties`. Downloaded archives are cached in `addon/gmp-menu/`; delete an archive to download it again. When the plugin is enabled in the editor, it also enables the GMP Menu.

### <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="20"> Gradle Configuration

The `common/gradle/libs.versions.toml` defines dependency versions:

```toml
[versions]
android-plugin = "8.5.0"
kotlin = "1.9.0"
...

[libraries]
...

[plugins]
android-library = { id = "com.android.library", version.ref = "android-plugin" }
kotlin-android = { id = "org.jetbrains.kotlin.android", version.ref = "kotlin" }
```

### <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="20"> Local Configuration

Create `common/local.properties` to configure machine-specific paths. This file is gitignored and must be created locally.

#### Android SDK Location

```properties
# Windows
sdk.dir=C\:\\Users\\YourUsername\\AppData\\Local\\Android\\Sdk

# macOS/Linux
sdk.dir=/Users/YourUsername/Library/Android/sdk

# Linux (alternate)
sdk.dir=/usr/lib/android-sdk
```

#### Godot Directory (iOS — optional)

By default, the iOS build scripts download and use the Godot source from `ios/godot/` inside the project. If you want to use a Godot source tree located elsewhere on your machine (e.g. to share it across multiple plugin projects), set `godot.dir` in `local.properties`:

```properties
# Use a shared Godot source directory outside the project
godot.dir=/path/to/your/shared/godot
```

When `godot.dir` is not set, the build uses the `ios/godot/` directory. The path supports `~` and environment variable expansion.

#### Godot Android Library (AAR — optional)

By default, the Godot Android AAR libary file is expected to be placed inside `android/libs/` directory inside the project. If you want to use a location elsewhere on your machine (e.g. to share it across multiple plugin projects), set `lib.dir` in `local.properties`:

```properties
# Use a shared Godot AAR library directory outside the project
lib.dir=/path/to/your/shared/aar
```

When `lib.dir` is not set, the build uses the `android/libs/` directory. The path supports `~` and environment variable expansion.

#### Godot Editor Directory (integration tests - optional)

The integration tests download the Godot editor for the version in `common/config/godot.properties` into `addon/godot-editor/`. To keep one cached copy for several plugin projects, set `godot.editor.dir` in `local.properties`:

```properties
# Cache the Godot editor used by the integration tests outside the project
godot.editor.dir=/path/to/your/shared/godot-editor
```

The editor is stored in a `<version>-<releaseType>/<platform>/` subdirectory, so different Godot versions can be cached side by side.

#### GMP Menu Directory (optional)

The GMP Menu release archives are cached in `addon/gmp-menu/`. To share them across plugin projects, set `gmp.menu.dir` in `local.properties`:

```properties
# Cache the GMP Menu release archives outside the project
gmp.menu.dir=/path/to/your/shared/gmp-menu
```

**Note:** The Godot headers directory must contain a `GODOT_VERSION` file whose content matches the `godotVersion` property in `common/config/godot.properties`. The `downloadGodotHeaders` Gradle task creates this file automatically when it downloads the headers. If the directory already exists but contains a different version, the build will fail with a clear error message - run `./script/build_ios.sh -gG` to remove the old directory and re-download the correct version.

### <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="20"> iOS Configuration

The `ios/config/config.properties` file contains iOS-specific settings:

```properties
# iOS deployment target
platform_version=15.0

# Swift language version (required - must match your Xcode project)
swift_version=5.9

# iOS system framework dependencies
frameworks=Foundation.framework,...

# Embedded iOS external framework dependencies
embedded_frameworks=res://ios/framework/*.xcframework,...

# Linker flags
flags=-ObjC,-Wl,...

# Files to include in the app bundle
bundle_files=res://assets/VisionPlugin/face_landmarker.task

# iOS Simulator used by the testiOS task (see iOS Unit Tests below)
test_platform=iOS Simulator
test_destination_name=iPhone 17
test_os=latest
```

The `frameworks`, `embedded_frameworks`, `flags`, and `bundle_files` values are comma-separated lists. The build system parses them into typed lists at configuration time (`IosConfig.kt`) - blank entries are ignored. Values are used as-is for token replacement in GDScript templates and passed directly to `xcodebuild`.

`test_platform`, `test_destination_name`, and `test_os` configure the simulator used to run iOS unit tests - they are matched against `xcrun simctl list devices` to boot a simulator and build the `xcodebuild -destination` value (see [iOS Unit Tests](#ios-unit-tests)). Unlike the other `ios.properties` values, these are **not** exposed as GDScript tokens.

GDScript templates may reference the following tokens for iOS values set in `ios.properties` and `spm_dependencies.json`:

| Token                    | Source                        | GDScript type  |
|--------------------------|-------------------------------|----------------|
| `@iosFrameworks@`        | `frameworks` (ios.properties) | quoted strings |
| `@iosEmbeddedFrameworks@`| `embedded_frameworks`         | quoted strings |
| `@iosLinkerFlags@`       | `flags`                       | quoted strings |
| `@iosBundleFiles@`       | `bundle_files`                | quoted strings |
| `@spmDependencies@`      | `spm_dependencies.json`       | GDScript dicts |

The `@spmDependencies@` token produces GDScript dictionary literals with StringName keys and no outer brackets (see [`IosConfig` SPM Dependencies](#iosconfig-spm-dependencies) for the exact format).

SPM dependencies are configured in the `ios/config/spm_dependencies.json` file in the following format:

```json
[
  {
    "url": "https://github.com/Alamofire/Alamofire",
    "version": "5.8.1",
    "products": [
      "Alamofire",
      "AlamofireImage"
    ]
  },
  {
    "url": "https://github.com/kishikawakatsumi/KeychainAccess",
    "version": "4.2.2",
    "products": [
      "KeychainAccess"
    ]
  }
]
```

If the plugin has no SPM dependencies:

```json
[

]
```

Dependencies declared in `spm_dependencies.json` are added to the **main plugin target** (`<pluginModuleName>_plugin`) as compile-only (`--no-link`) dependencies via `script/spm_manager.rb` - they're available for the Swift compiler to resolve imports against, but are not linked into the plugin's static library. The consuming Godot app links them independently at export time using the committed `Package.resolved`.

#### Test-only SPM Dependencies

If a package is needed only by the XCTest target (e.g. a mocking or test-assertion library), declare it in the optional `ios/config/spm_test_dependencies.json` file, using the same `url`/`version`/`products` format as `spm_dependencies.json`. Dependencies in this file are added to the `<pluginModuleName>_plugin_tests` target as normal (compile **and** link) dependencies and are never injected into the main plugin target. If the file does not exist, no test-only dependencies are added and `updateSPMDependencies` logs a warning and skips that step.

---

## <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="24"> Development Workflow

### Initial Setup

1. **Clone the repository:**
   ```bash
   git clone https://github.com/godot-mobile-plugins/godot-plugin-template.git
   cd godot-plugin-template
   ```

2. **Configure Android SDK:**
   ```bash
   echo "sdk.dir=/path/to/your/android-sdk" > common/local.properties
   ```

3. **First build:**
   ```bash
   # Android only
   ./script/build.sh -a -- -b

   # iOS only (macOS) - downloads Godot automatically
   ./script/build.sh -i -- -A
   ```

### Making Changes

1. **Edit source code:**
   - Android: `android/src/main/`
   - iOS: `ios/src/`
   - GDScript templates: `addon/src/`

2. **Build and test:**
   ```bash
   # Quick Android build
   ./script/build.sh -a -- -b

   # Install to demo app
   ./script/build.sh -D

   # Run demo in Godot to test
   cd demo
   godot project.godot
   ```

3. **Iterate:**
   - Make changes
   - Rebuild with `./script/build.sh -a -- -cb` or  `./script/build.sh -i -- -cb`
   - Test in demo app
   - Repeat until tests pass

---

## <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="24"> Building

There are three main build scripts located in the `script` directory.

- `build.sh` - the main build script
- `build_android.sh` - build script for Android platform
- `build_ios.sh` - build script for iOS platform

### <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="20"> Cross-Platform Builds

Cross-platform builds with the `build.sh` script.

#### Build Options

| Option | Description |
|--------|-------------|
| `-a` | Build plugin for Android platform (`-a -- -h` for all options) |
| `-i` | Build plugin for iOS platform (`-i -- -h` for all options) |
| `-b` | Build plugin for both Android and iOS platforms |
| `-c` | Remove existing builds |
| `-C` | Remove existing builds and archives |
| `-d` | Uninstall plugin from demo app |
| `-D` | Install plugin to demo app |
| `-f` | Fix source code format issues |
| `-A` | Create Android release archive |
| `-I` | Create iOS release archive |
| `-M` | Create multi-platform release archive |
| `-R` | Create all release archives |
| `-t` | Run tests (Android + iOS) |
| `-v` | Verify source code format compliance |

#### Output Locations

- **GDScript code:** `addon/build/output/`
- **Debug AAR:** `android/build/outputs/aar/*-debug.aar`
- **Release AAR:** `android/build/outputs/aar/*-release.aar`
- **Built plugin:** `common/build/plugin/`
- **Release archive:** `release/NotificationSchedulerPlugin-*-v*.zip`

---

### <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="20"> Android Builds

#### Quick Reference

```bash
# Clean and build Android debug
./script/build.sh -a -- -cb

**Note:** Options after `--` are passed to `build_android.sh`

# Clean and build Android release
./script/build.sh -a -- -cbr

# Install Android plugin to demo app
./script/build_android.sh -D

# Uninstall Android plugin from demo app
./script/build_android.sh -d

# Create Android release archive
./script/build_android.sh -R
```

#### Build Options

| Option | Description |
|--------|-------------|
| `-b` | Build plugin for Android platform (debug build variant by default) |
| `-c` | Clean Android build |
| `-d` | Uninstall Android plugin from demo app |
| `-D` | Install Android plugin to demo app |
| `-f` | Fix source code format issues |
| `-h` | Display script usage information |
| `-r` | Build Android plugin with release build variant |
| `-R` | Create Android release archive |
| `-t` | Run Android unit tests (prints per-suite pass/fail table and code coverage) |
| `-v` | Verify source code format compliance |

#### Android Studio

If using Android Studio, make sure to open the root Gradle project from the `common` directory.

---

### <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="20"> iOS Builds

#### Quick Reference

```bash
# Clean and run iOS debug build
./script/build.sh -i -- -cb

**Note:** Options after `--` are passed to `build_ios.sh`

# Full build (first time - downloads Godot)
./script/build_ios.sh -A

# Clean and rebuild (reuses Godot)
./script/build_ios.sh -ca

# Full clean rebuild (removes Godot)
./script/build_ios.sh -cgA

# Clean, build and create archive
./script/build_ios.sh -cbBR

# Custom timeout for header generation (seconds)
./script/build_ios.sh -H -t 60
```

#### Build Options

| Option | Description |
|--------|-------------|
| `-a` | Generate headers, add packages, and build |
| `-A` | Download Godot + full build |
| `-b` | Run debug build |
| `-B` | Run release build |
| `-c` | Clean existing build |
| `-d` | Uninstall iOS plugin from demo app |
| `-D` | Install iOS plugin to demo app |
| `-f` | Fix source code format issues |
| `-g` | Remove Godot headers directory |
| `-G` | Download Godot headers |
| `-h` | Display help |
| `-H` | Generate Godot headers |
| `-p` | Remove SPM packages |
| `-P` | Add SPM packages |
| `-R` | Create release archive |
| `-s` | Simulator build; use with `-b` for simulator debug, `-B` for simulator release |
| `-t` | Run iOS unit tests (requires macOS and Xcode; Godot headers must be present) |
| `-v` | Verify source code format compliance |

#### Build Process Explained

The iOS build process involves several steps:

1. **Download Godot** (if needed):
   - Downloads the official Godot binary from GitHub
   - Version specified in `config.properties`
   - Extracted to `ios/godot/` by default, or to the path set by `godot.dir` in `common/local.properties`
   - The download is skipped if the correct version is already present (checked via a `GODOT_VERSION` file)
   - If the directory exists but contains a different version, the build fails with a clear error - run `./script/build_ios.sh -gG` to switch versions

2. **Validate Swift Version**:
   - Reads `swift_version` from `ios/config/ios.properties`
   - Fails early with a clear error if the property is missing or blank
   - Syncs the version into `plugin.xcodeproj/project.pbxproj` automatically

3. **Validate Godot Version**:
   - Confirms the `GODOT_VERSION` file in the Godot headers directory matches `godotVersion` in `godot.properties`

4. **Update & Resolve SPM Packages**:
   - Reads main-target dependency definitions from `ios/config/spm_dependencies.json` and injects them into the `<pluginModuleName>_plugin` target via `script/spm_manager.rb` (requires Ruby and the `xcodeproj` gem) as compile-only (`--no-link`) dependencies
   - If `ios/config/spm_test_dependencies.json` exists, injects its dependencies into the `<pluginModuleName>_plugin_tests` target as normal compile-and-link dependencies (see [Test-only SPM Dependencies](#test-only-spm-dependencies))
   - Resolves both the plugin and test schemes with `xcodebuild -resolvePackageDependencies`

5. **Build XCFrameworks**:
   - Builds up to four variants via `xcodebuild archive` against the `plugin.xcodeproj/project.xcworkspace` workspace:
     - `buildiOSDebug` - device (arm64), debug
     - `buildiOSRelease` - device (arm64), release
     - `buildiOSDebugSimulator` - simulator (arm64/x86_64), debug
     - `buildiOSReleaseSimulator` - simulator (arm64/x86_64), release
   - The `-s` flag selects simulator variants; without it, device variants are built
   - Archives are created as `.xcarchive` bundles under `ios/build/lib/`
   - After archiving, any compiled object files belonging to linked SPM dependencies are stripped from the plugin's own static library with `ar -d` (Xcode's `--no-link` only prevents Frameworks-phase linking - it still archives every compiled SPM object into the `.a` via `libtool`), so the resulting `{PluginName}.a` contains only the plugin's own object files
   - XCFrameworks combining device and simulator slices are assembled in `ios/build/framework/`
   - **Only the plugin's own xcframeworks** (`PluginName.debug.xcframework`, `PluginName.release.xcframework`) are copied into the plugin directory and included in release archives
   - SPM dependency xcframeworks produced in `ios/build/DerivedData/` are **not** bundled in the archive; they are resolved by Xcode at Godot iOS export time using the `Package.resolved` file that is committed alongside the Xcode project

#### Output Locations

- **Godot headers:** `ios/godot/` (default) or path set by `godot.dir` in `common/local.properties`
- **Godot iOS Simulator library (test runs only):** `<godot dir>/bin/libgodot.ios.template_debug.arm64.simulator.a`, downloaded automatically by `downloadGodotiOSLibrary` the first time `testiOS` runs
- **Build artifacts:** `ios/build/`
- **xcarchives:** `ios/build/lib/ios_debug.xcarchive`, `ios_release.xcarchive`, `sim_debug.xcarchive`, `sim_release.xcarchive`
- **Plugin XCFrameworks:** `ios/build/framework/NotificationSchedulerPlugin.debug.xcframework`, `NotificationSchedulerPlugin.release.xcframework`
- **Release archive:** `release/NotificationSchedulerPlugin-iOS-v*.zip`

> **Note:** Release archives (iOS and Multi) contain only the plugin's own xcframeworks. SPM dependency xcframeworks are intentionally excluded — they are fetched and linked by Xcode at Godot iOS export time using the `Package.resolved` committed with the Xcode project.

---

## <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="24"> Code Formatting

The project enforces consistent formatting across all source languages. Two aggregate tasks are available via the main build script:

```bash
# Verify all source code format compliance
./script/build.sh -v

# Fix all source code format issues
./script/build.sh -f
```

2. **Generate Headers**:
   - Starts a Godot build to generate C++ headers
   - Timeout prevents full Godot build (we only need headers)
   - Default timeout: 40 seconds (increase if needed)

| Check task | Fix task | Language | Tool | Module |
|------------|----------|----------|------|--------|
| `checkGdscriptFormat` | `formatGdscriptSource` | GDScript | gdformat | addon |
| `checkJavaFormat` | `rewriteRun` | Java | Checkstyle / OpenRewrite | android |
| `checkXmlFormat` | `formatXml` | XML | Prettier | android |
| `checkObjCFormat` | `formatObjCSource` | ObjC / C++ | clang-format | ios |
| `checkSwiftFormat` | `formatSwiftSource` | Swift | swiftlint | ios |
| `checkKtsFormat` | `formatKtsSource` | Gradle KTS | ktlint | common |
| `checkBashScriptFormat` | `applyBashScriptFormat` | Bash | shellcheck | common |
| `checkRubyScriptFormat` | `applyRubyScriptFormat` | Ruby | Rubocop | common |
| `checkEditorConfig` | _(n/a)_ | All files | editorconfig-checker | common |

4. **Build XCFrameworks**:
   - Builds for iOS device (arm64)
   - Builds for iOS simulator (arm64, x86_64)
   - Creates universal XCFrameworks for debug and release

#### Output Locations

Sub-tasks that require external tools (`ktlint`, `shellcheck`, `editorconfig-checker`, `clang-format`, `swiftlint`, `gdformat`, `rubocop`) will fail with a clear error if the tool is not found on `PATH`. See [Prerequisites](#-prerequisites) for installation instructions.

---

## <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="24"> Testing

### Running All Tests

Run unit tests for both platforms with a single command from the repository root:

```bash
./script/build.sh -t
```

This delegates to `:android:printTestSummary` and `:ios:testiOS` in sequence. The command exits non-zero if any test on either platform fails.

In order to clean test results and rerun tests, use the following options:

```bash
./script/build.sh -ct
```

---

### Android Unit Tests

Android tests are written with **JUnit 5** and **Mockito** and live under `android/src/test/`.

#### Running Android tests

```bash
# Run all Android tests, print per-suite summary, and show coverage
./script/build_android.sh -t

# Or via Gradle directly
cd common
./gradlew :android:printTestSummary
```

#### What the pipeline does

The `printTestSummary` Gradle task orchestrates three steps automatically:

| Step | Gradle Task | Description |
|------|-------------|-------------|
| 1 | `testDebugUnitTest` | Runs all JUnit 5 tests. `ignoreFailures=true` is set so coverage always runs even if tests fail. |
| 2 | `createDebugUnitTestCoverageReport` | Generates the JaCoCo XML and HTML coverage report. |
| 3 | `printTestSummary` | Prints a per-suite pass/fail table and overall coverage summary to the console, then exits non-zero if any tests failed. |

`printTestSummary` reads the JUnit XML results and the JaCoCo XML report itself (Android-specific). The tables and the failure check come from the shared build logic in `common/build-logic/src/main/java/TestReporting.kt`, which iOS also uses (see [Shared test reporting](#shared-test-reporting)).

#### Test dependencies

Test library versions are managed in `common/gradle/libs.versions.toml`. The version catalog uses a naming convention to assign dependencies to the correct configurations automatically:

| Alias prefix | Gradle configuration |
|---|---|
| `test-` | `testImplementation` |
| `test-runtime-` | `testRuntimeOnly` |

Current test dependencies:

| Library | Version | Purpose |
|---------|---------|---------|
| `org.junit.jupiter:junit-jupiter` | 6.0.3 | JUnit 6 test runner |
| `org.mockito:mockito-core` | 5.23.0 | Mocking framework |
| `org.mockito:mockito-junit-jupiter` | 5.23.0 | JUnit Mockito integration |
| `org.junit.platform:junit-platform-launcher` | 6.0.3 | Required test runtime launcher |

#### Output

- **HTML coverage report:** `android/build/reports/coverage/test/debug/index.html`
- **XML coverage report:** `android/build/reports/coverage/test/debug/report.xml`
- **Test results XML:** `android/build/test-results/testDebugUnitTest/`

#### Writing new Android tests

Place new test files under `android/src/test/java/` (or `kotlin/`) mirroring your main source package. JUnit 5 and Mockito are available without any additional configuration.

---

### iOS Unit Tests

iOS tests are written with **XCTest** and live under `ios/src/test/unit/`. There are two test files:

| File | Language | Coverage |
|------|----------|---------|
| `NotificationSchedulerTests.swift` | Swift | `NotificationScheduler` class — init, `isActiveKey`, `onThisHappened` callback, ObjC bridging, concurrency |
| `NotificationSchedulerLoggerTests.mm` | Objective-C++ | `notification_scheduler_log` global — initialization, all log levels, format string handling |

The tests are compiled into the `notification_scheduler_plugin_tests` Xcode test bundle target, which declares a dependency on the main `notification_scheduler_plugin` static library target. The Xcode scheme used by the build system is `notification_scheduler_plugin_tests`, run against the `plugin.xcodeproj/project.xcworkspace` workspace (rather than the bare `.xcodeproj`) so that SPM test dependencies resolve correctly.

#### Running iOS tests

```bash
# Run all iOS tests and print a pass/fail + coverage summary
./script/build_ios.sh -t

# Or via Gradle directly
cd common
./gradlew :ios:testiOS
```

> **Note:** iOS tests require macOS and Xcode. Godot headers and the Godot iOS Simulator debug library are downloaded automatically as part of the `testiOS` task graph the first time tests run (skipped if already present) - there's no need to run `./script/build_ios.sh -G` first.

#### What the pipeline does

Running `testiOS` triggers the following, in order:

1. **Download prerequisites** - `downloadGodotHeaders` and `downloadGodotiOSLibrary` fetch the Godot headers and the `libgodot.ios.template_debug.arm64.simulator.a` static library into the configured Godot directory.
2. **Validate configuration** - `validateGodotVersion` and `validateSwiftVersion` check the downloaded Godot version and the configured `swift_version`; `syncSwiftVersionToPbxproj` writes `swift_version` into `project.pbxproj`.
3. **Resolve SPM dependencies** - `resolveSPMDependencies` resolves both the plugin and test schemes.
4. **Boot the simulator** - `bootiOSSimulator` looks up the simulator named by `test_destination_name` in `ios/config/ios.properties` via `xcrun simctl list devices`, boots it headlessly, and waits (up to 30s) for it to finish booting.
5. **Run the tests**, with code coverage enabled, against the booted simulator:
   ```
   xcodebuild test
     -workspace ios/plugin.xcodeproj/project.xcworkspace
     -scheme notification_scheduler_plugin_tests
     -destination 'id=<booted simulator UDID>'
     -derivedDataPath ios/build/DerivedData
     -resultBundlePath ios/build/TestResults/testiOS.xcresult
     -enableCodeCoverage YES
     GODOT_DIR=<godot dir>
     SWIFT_VERSION=<swift_version>
   ```
   If no simulator UDID is available (e.g. `bootiOSSimulator` was skipped and `SIMULATOR_UDID` isn't set in the environment), the destination falls back to `platform=<test_platform>,name=<test_destination_name>,OS=<test_os>` built from `ios.properties`.
6. **Print a summary** - `testiOS` is `finalizedBy` `printTestSummaryiOS`, which reads the `.xcresult` bundle with `xcrun xcresulttool` and `xcrun xccov` (iOS-specific) and prints the shared TEST RESULTS table (per-suite pass/fail counts) and CODE COVERAGE table (line coverage per target). See [Shared test reporting](#shared-test-reporting).

`testiOS` ignores the `xcodebuild` exit code so the summary always runs; `printTestSummaryiOS` then fails the build if any test failed.

#### Output

- **Test result bundle:** `ios/build/TestResults/testiOS.xcresult`
- **Console summary:** printed automatically after every `testiOS` run by `printTestSummaryiOS`

#### Xcode project wiring

The test target is wired into the Xcode project as follows:

| Concern | Detail |
|---------|--------|
| Target name | `notification_scheduler_plugin_tests` |
| Product type | `com.apple.product-type.bundle.unit-test` |
| Scheme file | `ios/plugin.xcodeproj/xcshareddata/xcschemes/notification_scheduler_plugin_tests.xcscheme` |
| Linked library | `libnotification_scheduler_plugin.a` (the main plugin target) |
| Target dependency | `notification_scheduler_plugin` (built before tests run) |
| Header search paths | `$(SRCROOT)/src`, `$(CONFIGURATION_TEMP_DIR)/notification_scheduler_plugin.build/DerivedSources` |

#### Writing new iOS tests

Swift tests: add a new `XCTestCase` subclass to `ios/src/test/unit/` and register the file in the `notification_scheduler_plugin_tests` target's Sources build phase in `project.pbxproj`.

Objective-C++ tests: add a `.mm` file to `ios/src/test/unit/`. Import `notification_scheduler_logger.h` for logger access or `notification_scheduler_plugin.h` for the plugin class. Add the file to the Sources build phase the same way.

> **Note on Godot engine classes:** `NotificationSchedulerPlugin` (the `Object` subclass), `notification_scheduler_plugin_init()`, and `notification_scheduler_plugin_deinit()` all depend on `memnew`/`memdelete` and `Engine::get_singleton()`, which are Godot engine internals unavailable in a plain XCTest host. Test those paths using GDScript integration tests via the Godot editor or the [GUT](https://github.com/bitwes/Gut) framework instead.

---

### Integration Tests (headless Godot)

The integration tests start the Godot editor binary in headless mode (no window) and check the plugin's GDScript side: that the generated addon files load without errors, and that the `NotificationScheduler` node behaves correctly when the mobile (Android/iOS) part of the plugin is missing, as on desktop. They use a small custom runner and do not need the Android SDK, Xcode, or a device. Supported on macOS and Linux.

#### Enabling

The tests are controlled by `integrationTests.enabled` in `common/config/build.properties`:

```properties
integrationTests.enabled=true
```

When the key is `false` or absent, `runIntegrationTests` only prints a notice; nothing is downloaded.

#### Configuring

- **Godot version:** taken from `godotVersion` and `godotReleaseType` in `common/config/godot.properties`, the same values used for the Android library and iOS headers. Nothing else needs to change when you update Godot.
- **Editor cache:** the editor is downloaded once by `downloadGodotEditor` into `addon/godot-editor/<version>-<releaseType>/<platform>/` and reused on later runs. Set `godot.editor.dir` in `common/local.properties` to use another location (see [Local Configuration](#-local-configuration)). Delete the directory to force a fresh download.

#### Running integration tests

```bash
cd common
./gradlew :addon:runIntegrationTests
```

#### What the pipeline does

| Step | Gradle Task | Description |
|------|-------------|-------------|
| 1 | `downloadGodotEditor` | Downloads `Godot_v<version>-<releaseType>_<platform>.zip` from `godotengine/godot-builds` releases and extracts it. Skipped when the matching version is already cached. |
| 2 | `prepareIntegrationTestProject` | Generates the addon GDScript (`generateGDScript`, `generateSharedGDScript`, `installGmpMenu`, `copyAssets`) and assembles a Godot project in `addon/build/integration-test/project/` from `addon/src/test/integration/` plus the generated `addons/` folders. The demo project is not used. |
| 3 | `runIntegrationTests` | Runs `godot --headless --import` so global classes are registered, then runs `res://runner/IntegrationTestRunner.gd`. The runner writes one JUnit XML file per suite; the task prints them with the shared TEST RESULTS table and fails the build if any test failed or Godot exited with an error. |

Godot's import log is saved to `addon/build/integration-test/import.log`.

#### Output

- **Test results XML:** `addon/build/test-results/integrationTest/TEST-<suite>.xml` (standard JUnit format)
- **Console:** one `PASS`/`FAIL` line per test, followed by the TEST RESULTS table

Errors and warnings that a test triggers on purpose (for example, a method called while the native plugin is missing) are printed by Godot as `ERROR:` or `WARNING:` lines with a backtrace. They are expected when the test passes.

#### Layout

```text
addon/src/test/integration/
├-- project.godot                    # Minimal project settings for the test project
├-- runner/
│   ├-- IntegrationTestRunner.gd     # Entry point: finds suites, runs tests, writes JUnit XML
│   ├-- IntegrationTest.gd           # Base class for test suites (assertions, expect_error)
│   └-- ErrorCollector.gd            # Captures engine errors so unexpected ones fail the test
└-- tests/
    ├-- test_notification_scheduler_loading.gd          # Addon files load without errors
    └-- test_notification_scheduler_without_native.gd   # Behavior when the mobile plugin is missing
```

#### Writing new integration tests

1. Add a file to `addon/src/test/integration/tests/` whose name ends in `.gd` (by convention `test_<topic>.gd`). Each file is one suite.
2. Make it `extends IntegrationTest` and add methods whose names start with `test_`. Tests may use `await`; optional `before_each()` / `after_each()` run around every test.
3. Run `./gradlew :addon:runIntegrationTests`.

```gdscript
extends IntegrationTest


func test_node_can_be_added_to_tree() -> void:
	var __node: NotificationScheduler = NotificationScheduler.new()
	tree.root.add_child(__node)
	await wait_frames()
	expect_warning("singleton not found")  # Expected: no native plugin on desktop
	assert_true(__node.is_inside_tree())
	__node.free()
```

Available helpers: `assert_true`, `assert_false`, `assert_eq`, `assert_not_null`, `expect_error(substring, count = 1)`, `expect_warning(substring, count = 1)`, `wait_frames(count = 1)` and the `tree` (`SceneTree`) property.

Every engine error logged during a test (including `push_error` and script errors) fails the test unless the test consumes it with `expect_error()`. Warnings (`push_warning`) don't fail a test; use `expect_warning()` to check that one was logged. Errors logged while a suite script is loading are reported as a failed `_load_suite` test case.

The tests run on a Godot editor build, like a project run from the editor. There the plugin node reports the missing mobile singleton as a warning; inside the editor it reports nothing, and exported builds report it as an error.

---

### Shared test reporting

Both platforms print their test summaries with shared code in `common/build-logic/src/main/java/TestReporting.kt`. Each platform build script reads its own results and passes them in:

| Shared API | Purpose |
|------------|---------|
| `SuiteResult` | Pass/fail/skip counts for one test suite. |
| `printTestResultsTable(suites, emptyNotice)` | Prints the TEST RESULTS table, or the `emptyNotice` lines when there are no results. Returns `true` if any test failed. |
| `failBuildIfTestsFailed(suites, dash)` | Throws a `GradleException` ("N test(s) failed ...") when any test failed. Call it after printing both tables. |
| `CoverageRow` | One CODE COVERAGE row: name, covered, total (missed and percentage are derived). |
| `printCoverageTable(nameHeader, rows, emptyNotice, headerNotes)` | Prints the CODE COVERAGE table with Covered / Missed / Total / Coverage columns. |

JUnit XML result files are read by `parseSuiteResults()` in `common/build-logic/src/main/java/JUnitResults.kt`, which is used by both the Android unit tests and the integration tests. The integration tests print only the TEST RESULTS table (no coverage).

Android fills the coverage table with one row per JaCoCo counter (`Metric` column: Instructions, Branches, Lines, Methods, Classes). iOS fills it with one row per build target (`Target` column, line coverage). To change how the tables look, edit `TestReporting.kt`. To change how results are read, edit the platform build script (`android/android-build.gradle.kts` or `ios/ios-build.gradle.kts`).

---

### Testing in the Demo App

Manual end-to-end testing via the demo Godot project:

1. **Install plugin to demo:**
   ```bash
   ./script/build.sh -D
   ```

2. **Open demo project:**
   ```bash
   cd demo
   godot project.godot
   ```

3. **Run and test features:**

### Android Testing

```bash
# Build and install
./script/build.sh -caD

# Export Android build from Godot
# Install on device/emulator
adb install demo/export/android/demo.apk

# View logs
adb logcat | grep -i NotificationScheduler
```

### iOS Testing (macOS only)

```bash
# Build and install
./script/build.sh -I -D

# Open in Xcode
cd demo
open ios/demo.xcodeproj

# Build and run on simulator/device from Xcode
```

### Automated Testing

Consider adding:
- Unit tests for native code
- UI tests for demo app
- CI/CD pipeline (GitHub Actions)

---

## <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="24"> Creating Releases

### Full Multi-Platform Release

```bash
# Create all release archives
./script/build.sh -R
```

This creates:
- `release/NotificationSchedulerPlugin-Android-v*.zip`
- `release/NotificationSchedulerPlugin-iOS-v*.zip`
- `release/NotificationSchedulerPlugin-Multi-v*.zip` (combined)

### Platform-Specific Releases

```bash
# Create all release archives
./script/build.sh -R

# Create only Android release archive
./script/build.sh -A

# Create only iOS release archive
./script/build.sh -I

# Create only multi-platform release archive
./script/build.sh -M
```

### Release Checklist

- [ ] Update version in `common/config/config.properties`
- [ ] Update versions in issue templates (`.github/ISSUE_TEMPLATE`)
- [ ] Test on both platforms
- [ ] Build release archives
- [ ] Create GitHub release
- [ ] Upload archives to release & publish
- [ ] Close GitHub milestone (creates a draft release with the archives and `gmp-release.json`)
- [ ] Post GitHub announcement
- [ ] Update Asset Library listing
- [ ] Update Asset Store listing

---

## <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="24"> GitHub Actions Workflows

This document describes each GitHub Actions workflow in `.github/workflows/`, covering what it does, when it runs, and which tools it relies on.

---

### Android Build (`android-build.yml`)

**Trigger:** Pull requests targeting `main` that touch any of the following paths:

- `common/config/**`
- `common/*.gradle.kts`
- `android/src/**`
- `android/*.gradle.kts`

**Runner:** `ubuntu-22.04`

**Purpose:**

Check that the Android plugin build completes successfully after each PR submission.

**What it does:**

Builds a debug Android AAR by invoking the `buildAndroidDebug` Gradle task from the `common` project directory. Before running the build, the workflow sets up the full toolchain: Node.js 22 (via `actions/setup-node`, or a manual tarball download when run locally with [act](https://github.com/nektos/act)), JDK 17 (Temurin distribution), and the Android SDK.

**Steps summary:**

| Step | Description |
|------|-------------|
| Checkout | Checks out the repository |
| Install Node (act) | Manual Node.js 22 install for local `act` runs |
| Setup Node (GitHub) | Standard Node.js 22 setup for GitHub-hosted runners |
| Set up JDK | Installs Temurin JDK 17 |
| Setup Android SDK | Installs the Android SDK via `android-actions/setup-android` |
| Build Android debug | Runs `./gradlew buildAndroidDebug` from `common/` |

---

### Android Code Style (`android-style.yml`)

**Trigger:** Pull requests targeting `main` that touch any of the following paths:

- `android/src/**/*.java`
- `android/src/**/*.kt`
- `android/src/**/*.xml`

**Runner:** `ubuntu-22.04`

**What it does:**

Enforces code style on all Android source files. Four independent checks are run in sequence:

1. **ktlint** — validates Kotlin source files against the project's ktlint rules.
2. **Checkstyle** — validates Java source files using the project's Checkstyle configuration at `.github/config/checkstyle.xml`. Checkstyle is downloaded directly from its GitHub releases at version 13.3.0.
3. **Prettier + XML plugin** — validates Android XML resource files using Prettier with the `@prettier/plugin-xml` plugin, configured by `.github/config/prettier.xml.json`.
4. **editorconfig-checker** — verifies that all `.java`, `.kt`, and `.xml` files comply with the repository's EditorConfig rules (final newlines, no trailing whitespace).

**Steps summary:**

| Step | Description |
|------|-------------|
| Checkout | Checks out the repository |
| Set up Java | Installs Temurin JDK 21 |
| Install ktlint | Uses the shared `.github/actions/install-ktlint` composite action |
| Run ktlint | Lints `android/src/**/*.kt` |
| Run Checkstyle | Downloads and runs Checkstyle 13.3.0 against `android/src` |
| Install Node | Uses the shared `.github/actions/install-node` composite action |
| Install Prettier and XML plugin | Runs `npm install --save-dev prettier @prettier/plugin-xml` |
| Check XML formatting | Runs `npx prettier --check` on `android/src/**/*.xml` |
| Install editorconfig-checker | Uses the shared `.github/actions/install-ec` composite action |
| Verify EditorConfig | Runs `editorconfig-checker` on all `.java`, `.kt`, and `.xml` files under `android/src` |

---

### Documentation (`docs.yml`)

**Trigger:** Pushes to `main` that touch any of the following paths:

- `docs/content/**`
- `.github/workflows/docs.yml`
- `docs/zensical.toml`

**Runner:** `ubuntu-22.04`

**Permissions:** `contents: read`, `pages: write`, `id-token: write`

**Concurrency:** Only one deployment runs at a time (`group: pages`); any in-progress run is cancelled when a new one starts.

**What it does:**

Builds and deploys the project's documentation site to GitHub Pages using the [Zensical](https://pypi.org/project/zensical/) static site generator. The built site is written to `docs/site/`, uploaded as a Pages artifact, and then deployed.

**Steps summary:**

| Step | Description |
|------|-------------|
| Configure Pages | Configures the GitHub Pages environment |
| Checkout | Checks out the repository |
| Setup Python | Installs Python 3.x |
| Install Dependencies | Upgrades pip and installs `zensical` |
| Build Documentation | Runs `zensical build --clean --config-file docs/zensical.toml` |
| Upload Pages | Uploads `docs/site` as a Pages artifact |
| Deploy Pages | Deploys the uploaded artifact to GitHub Pages |

---

### GDScript Code Style (`gdscript-style.yml`)

**Trigger:** Pull requests targeting `main` that touch any of the following paths:

- `addon/src/**/*.gd`
- `demo/**/*.gd`

**Runner:** `ubuntu-22.04`

**What it does:**

Validates GDScript formatting across the addon and demo directories using two tools:

1. **gdformat** (from [gdtoolkit](https://github.com/Scony/godot-gdscript-toolkit)) — checks formatting compliance with `--check` (dry run). The `.gdformatrc` configuration file is copied from `.github/config/` to the working directory before checking. Certain auto-generated files are excluded: `AdmobPlugin.gd` and `MediationNetwork.gd` in the addon, and `Main.gd` in the demo. Files under `demo/addons/` are also excluded.
2. **editorconfig-checker** — verifies final newlines and no trailing whitespace on all `.gd` files (same exclusion for `demo/addons/`).

**Steps summary:**

| Step | Description |
|------|-------------|
| Checkout | Checks out the repository |
| Install gdtoolkit | Creates a Python venv at `/opt/gdtoolkit`, installs `gdtoolkit`, adds it to `$GITHUB_PATH` |
| Verify Formatting | Copies `.gdformatrc`, runs `gdformat --check` on addon and demo `.gd` files |
| Install editorconfig-checker | Uses the shared `.github/actions/install-ec` composite action |
| Verify EditorConfig | Runs `editorconfig-checker` on all `.gd` files in addon and demo |

---

### Gradle Kotlin DSL Style (`gradle-kts-style.yml`)

**Trigger:** Pull requests targeting `main` that touch any of the following paths:

- `addon/*.gradle.kts`
- `android/*.gradle.kts`
- `common/*.gradle.kts`

**Runner:** `ubuntu-22.04`

**What it does:**

Validates formatting of all Gradle Kotlin DSL build files using two tools:

1. **ktlint 1.8.0** — checks all `*.gradle.kts` files at the root of `addon/`, `android/`, and `common/`.
2. **editorconfig-checker 3.6.1** — verifies final newlines and no trailing whitespace on the same set of files.

**Steps summary:**

| Step | Description |
|------|-------------|
| Checkout | Checks out the repository |
| Install Node | Uses the shared `.github/actions/install-node` composite action |
| Set up JDK | Installs Temurin JDK 17 |
| Install ktlint | Uses the shared `.github/actions/install-ktlint` composite action with version `1.8.0` |
| Run ktlint | Runs `ktlint` on all `*.gradle.kts` files in `addon/`, `android/`, and `common/` |
| Install editorconfig-checker | Uses the shared `.github/actions/install-ec` composite action with version `3.6.1` |
| Verify EditorConfig | Runs `editorconfig-checker` on the same set of files |

---

### Integration CI (`integration-ci.yml`)

**Trigger:** Pull requests targeting `main` that touch any of the following paths:

- `common/config/**`
- `common/**/*.gradle.kts`
- `common/build-logic/src/**`
- `addon/config/**`
- `addon/src/**`
- `addon/**/*.gradle.kts`

**Runner:** `ubuntu-22.04`

**Purpose:**

Run the headless Godot integration tests for the plugin's GDScript side after each PR submission.

**What it does:**

Runs `./gradlew :addon:runIntegrationTests` from `common/`, which downloads the Godot editor for the configured Godot version, runs the tests headless and prints the TEST RESULTS table. The JUnit XML results are uploaded as the `integration-test-results` artifact even when tests fail, and the job then fails if any test failed. The step is skipped (and the job passes) when `integrationTests.enabled` is not `true`.

**Steps summary:**

| Step | Description |
|------|-------------|
| Checkout | Checks out the repository |
| Set up JDK | Installs Temurin JDK 17 |
| Make Gradle wrapper executable | `chmod +x common/gradlew` |
| Run integration tests | Runs `./gradlew :addon:runIntegrationTests` (continues on error) |
| Upload integration test results | Uploads `addon/build/test-results/integrationTest/` |
| Fail job if tests failed | Re-fails the job after the upload |

---

### iOS Build (`ios-build.yml`)

**Trigger:** Pull requests targeting `main` that touch any of the following paths:

- `common/config/**`
- `common/*.gradle.kts`
- `ios/src/**`
- `ios/config/**`
- `ios/*.gradle.kts`
- `ios/*.xcodeproj/**`

**Runner:** `macos-latest`

**Purpose:**

Check that the iOS plugin build completes successfully after each PR submission.

**What it does:**

Builds a debug iOS xcframework. The workflow first downloads the Godot engine sources and generates the Godot header files (both via dedicated Gradle tasks that delegate to `script/build_ios.sh`), then runs the full `buildiOSDebug` Gradle task. This task depends on GDScript generation, iOS config generation, SPM dependency management, and the Xcode build itself.

**Steps summary:**

| Step | Description |
|------|-------------|
| Checkout | Checks out the repository |
| Install Node | Uses the shared `.github/actions/install-node` composite action |
| Set up JDK | Installs Temurin JDK 17 |
| Download Godot | Runs `./gradlew downloadGodot` from `common/` |
| Generate Godot Headers | Runs `./gradlew generateGodotHeaders` from `common/` |
| Build iOS debug | Runs `./gradlew buildiOSDebug` from `common/` |

---

### iOS Code Style (`ios-style.yml`)

**Trigger:** Pull requests targeting `main` that touch any of the following paths:

- `ios/src/**/*.m`
- `ios/src/**/*.mm`
- `ios/src/**/*.h`
- `ios/src/**/*.swift`

**Runner:** `macos-latest`

**What it does:**

Validates code style on all iOS source files. Three independent checks are run:

1. **SwiftLint** — lints Swift files under `ios/src/` using the configuration at `.github/config/.swiftlint.yml`. Output is formatted for GitHub Actions annotations.
2. **clang-format** — performs a dry-run check (`--dry-run --Werror`) on all Objective-C and Objective-C++ files (`.m`, `.mm`, `.h`) using the style rules in `.github/config/.clang-format`.
3. **editorconfig-checker** — verifies final newlines and no trailing whitespace on all `.m`, `.mm`, `.h`, and `.swift` files (installed via Homebrew).

**Steps summary:**

| Step | Description |
|------|-------------|
| Checkout | Checks out the repository |
| Install SwiftLint | Runs `brew install swiftlint` |
| Install clang-format | Runs `brew install clang-format` |
| Run SwiftLint | Runs `swiftlint lint` on all `*.swift` files under `ios/src` |
| Run clang-format check | Runs `clang-format --dry-run --Werror` on all `.m`, `.mm`, `.h` files under `ios/src` |
| Install editorconfig-checker | Runs `brew install editorconfig-checker` |
| Verify EditorConfig | Runs `editorconfig-checker` on all iOS source files |

---

### Properties File Style (`properties-style.yml`)

**Trigger:** Pull requests targeting `main` that touch any of the following paths:

- `common/config/*.properties`
- `ios/config/*.properties`

**Runner:** `ubuntu-22.04`

**What it does:**

Validates that all `.properties` configuration files comply with the repository's EditorConfig rules (final newlines and no trailing whitespace) using **editorconfig-checker**.

**Steps summary:**

| Step | Description |
|------|-------------|
| Checkout | Checks out the repository |
| Install editorconfig-checker | Uses the shared `.github/actions/install-ec` composite action |
| Validate properties formatting | Runs `editorconfig-checker` on `common/config/*.properties` and `ios/config/*.properties` |

---

### Script Code Style (`script-style.yml`)

**Trigger:** Pull requests targeting `main` that touch any of the following paths:

- `script/**/*.sh`
- `script/**/*.rb`

**Runner:** `ubuntu-22.04`

**What it does:**

Validates coding style for all shell and Ruby scripts under `script/`. Three tools are run in sequence:

1. **ShellCheck** (v0.10.0) — static analysis for shell scripts (`*.sh`). Downloaded as a pre-built binary.
2. **RuboCop** (1.85.0) — lints Ruby scripts using the configuration at `.github/config/.rubocop.yml`.
3. **editorconfig-checker** — verifies final newlines and no trailing whitespace on all `.sh` and `.rb` files.

**Steps summary:**

| Step | Description |
|------|-------------|
| Checkout | Checks out the repository |
| Install Node | Uses the shared `.github/actions/install-node` composite action |
| Install ShellCheck | Downloads ShellCheck v0.10.0 binary and adds it to `$GITHUB_PATH` |
| Run ShellCheck | Runs `shellcheck` on all `*.sh` files under `script/` |
| Set up Ruby | Installs Ruby 3.2 via `ruby/setup-ruby` with bundler cache |
| Install RuboCop | Runs `gem install rubocop -v 1.85.0` |
| Run RuboCop | Runs `rubocop --config .github/config/.rubocop.yml script` |
| Install editorconfig-checker | Uses the shared `.github/actions/install-ec` composite action |
| Verify EditorConfig | Runs `editorconfig-checker` on all `.sh` and `.rb` files under `script/` |

---

### Shared Composite Actions

Several workflows reference local composite actions under `.github/actions/` rather than repeating installation steps inline. The following shared actions are used across multiple workflows:

| Action | Used by |
|--------|---------|
| `install-node` | `android-style`, `gradle-kts-style`, `ios-build`, `script-style` |
| `install-ktlint` | `android-style`, `gradle-kts-style` |
| `install-ec` | `android-style`, `gdscript-style`, `gradle-kts-style`, `properties-style`, `script-style` |

---

## <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="24"> Installation

### <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="20"> Installing to Demo App

```bash
# Install both platforms
./script/build.sh -D

# Uninstall
./script/build.sh -d
```

### <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="20"> Installing to Your Project

```bash
# Using install script
./script/install.sh -t /path/to/your/project -z /path/to/NotificationSchedulerPlugin-*.zip

# Example
./script/install.sh -t ~/MyGame -z release/NotificationSchedulerPlugin-Multi-v6.1.zip
```

---

## <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="24"> Troubleshooting

### Common Build Issues

#### Android

**Problem:** Gradle version mismatch
```bash
# Solution: Use Gradle wrapper
cd common
./gradlew --version
./gradlew clean build
```

**Problem:** Dependency resolution failures
```bash
# Solution: Clear Gradle cache
rm -rf ~/.gradle/caches/
./gradlew clean build --refresh-dependencies
```

#### iOS

**Problem:** SPM package resolution fails
```bash
# Solution: Clear SPM cache and re-resolve
./script/build_ios.sh -pP
```

**Problem:** Header generation timeout
```bash
# Solution: Increase timeout
./script/build_ios.sh -H -t 120
```

**Problem:** Xcode build fails
```bash
# Solution: Clean derived data
rm -rf ios/build/DerivedData
./script/build_ios.sh -cb
```

**Problem:** Godot version mismatch when using a custom `godot.dir`
```
# The GODOT_VERSION file in the configured directory must match
# the godotVersion property in common/config/config.properties.
# Solution: remove and re-download Godot into the configured directory
./script/build_ios.sh -gG
```

**Problem:** Build cannot find Godot headers after setting `godot.dir`
```bash
# Verify the path is set correctly in common/local.properties:
#   godot.dir=/your/custom/path
# Then re-generate headers:
./script/build_ios.sh -H
```

**Problem:** "No such module" errors
```bash
# Solution: Ensure packages are added and resolved
./script/build_ios.sh -pP
```

**Problem:** `xcodeproj` gem missing (Ruby gem required for SPM management)
```bash
# Solution: install the gem manually
gem install xcodeproj --user-install
# The build system will also install it automatically if Ruby is available.
```

**Problem:** `ERROR: Simulator '<name>' not found` when running tests
```bash
# bootiOSSimulator matches test_destination_name from ios/config/ios.properties
# against available simulators. Solution: list available simulators and update
# test_destination_name to match an installed device:
xcrun simctl list devices available
```

#### Gradle / IDE

**Problem:** `build-logic` tasks rerun on every build (never `UP-TO-DATE`), or fail intermittently with missing generated files
```bash
# Cause: the IDE (e.g. VS Code Java extension) imports common/build-logic as a separate
# Gradle project, builds it with its own Gradle version, and writes to the same build/
# directory. Each build then deletes the other's outputs as stale.
# Confirm: run `./gradlew help --info` twice from common/ and look for
#   "Deleting stale output file" and "Output property ... has been removed".
# Solution (VS Code): exclude build-logic from Java project import in .vscode/settings.json:
#   "java.import.exclusions": ["**/node_modules/**", "**/.metadata/**",
#     "**/archetype-resources/**", "**/META-INF/maven/**", "**/common/build-logic/**"]
# Then close the IDE and remove the stale IDE-generated output:
rm -rf common/build-logic/bin common/build-logic/build common/build-logic/.gradle
```

#### Tests

**Problem:** Android tests fail with `ClassNotFoundException` for JUnit 5
```bash
# Solution: ensure the test runtime launcher is on the classpath.
# Check that common/gradle/libs.versions.toml includes:
#   test-runtime-junit-platform-launcher = { module = "org.junit.platform:junit-platform-launcher", ... }
# and that android-build.gradle.kts adds it as testRuntimeOnly.
```

**Problem:** Android coverage report is empty after test run
```bash
# Solution: testDebugUnitTest must run before createDebugUnitTestCoverageReport.
# Use printTestSummary (which sequences them correctly) rather than running
# createDebugUnitTestCoverageReport in isolation.
```

**Problem:** iOS tests fail with "scheme not found" error
```bash
# The scheme file must exist at:
#   ios/plugin.xcodeproj/xcshareddata/xcschemes/notification_scheduler_plugin_tests.xcscheme
# and the test target must be listed in the targets array of project.pbxproj.
# Verify both are present:
find ios/plugin.xcodeproj -name "notification_scheduler_plugin_tests.xcscheme"
grep "notification_scheduler_plugin_tests" ios/plugin.xcodeproj/project.pbxproj
```

**Problem:** iOS tests fail with "module not found" or linker errors
```bash
# The test target links against libnotification_scheduler_plugin.a.
# Ensure the main target was built before running tests:
./script/build_ios.sh -b   # build first
./script/build_ios.sh -t   # then test
```

**Problem:** iOS tests fail with Godot engine symbol errors (memnew, Engine::get_singleton)
```bash
# Tests that exercise NotificationSchedulerPlugin (the Godot Object subclass) or the
# bootstrap init/deinit functions require the Godot engine, which is not
# available in the XCTest host. Move those tests to GDScript integration tests.
```

**Problem:** `printTestSummaryiOS` reports "No xcresult bundle found"
```bash
# testiOS didn't produce a result bundle - usually because plugin.xcodeproj/
# project.xcworkspace is missing, or bootiOSSimulator failed to boot a
# simulator. Verify the simulator exists, then re-run:
xcrun simctl list devices available
./script/build_ios.sh -t
```

### Getting Help

- Check existing [GitHub Issues](https://github.com/godot-mobile-plugins/godot-notification-scheduler/issues)
- Check exısting [GitHub Discussions](https://github.com/godot-mobile-plugins/godot-notification-scheduler/discussions)
- Review [Godot documentation](https://docs.godotengine.org/)

---

## <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="24"> Contributing Guidelines

### Code Style

- **GDScript:** Follow [GDScript style guide](https://docs.godotengine.org/en/stable/tutorials/scripting/gdscript/gdscript_styleguide.html)
- **Java:** Follow [Google Java style guide](https://google.github.io/styleguide/javaguide.html)
- **Kotlin:** Follow [Android Kotlin style guide](https://developer.android.com/kotlin/style-guide)
- **Objective-C:** Follow [Google Objective-C style guide](https://google.github.io/styleguide/objcguide.html)
- **Swift:** Follow [Swift style guide](https://www.swift.org/documentation/api-design-guidelines/)

### Commit Messages

Use conventional commits format:

```
type(scope): subject

body

footer
```

Types: `feat`, `fix`, `docs`, `style`, `refactor`, `test`, `chore`

Examples:
```
feat(android): add support for native ads
fix(ios): resolve banner positioning issue
docs: update installation instructions
```

### Pull Request Process

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Make your changes
4. Test on both platforms
5. Commit with descriptive messages
6. Push to your fork
7. Open a Pull Request with:
   - Clear description of changes
   - Related issue numbers
   - Testing performed
   - Screenshots (if UI changes)

### Reporting Issues

Include:
- Plugin version
- Godot version
- Platform (Android/iOS)
- Device/OS version
- Steps to reproduce
- Expected vs actual behavior
- Relevant logs

---

## <img src="https://raw.githubusercontent.com/godot-mobile-plugins/godot-notification-scheduler/main/addon/src/main/icon.png" width="24"> Additional Resources

- [Godot Engine Documentation](https://docs.godotengine.org/)
- [Android Developer Documentation](https://developer.android.com/)
- [iOS Developer Documentation](https://developer.apple.com/documentation/)
- [Gradle Documentation](https://docs.gradle.org/)
