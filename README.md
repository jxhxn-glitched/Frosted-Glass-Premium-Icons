# Frosted Glass Premium Icons

A free Android icon pack with a dark, frosted-glass look. The name describes the visual style; every included icon and feature is free to use. There are no paid tiers, subscriptions, in-app purchases or locked features.

This repository contains the Android app, icon artwork, launcher mappings and build scripts.

## Development build

This branch contains work toward version 2.1.0. It is a development build and has not yet been tested across a range of devices and launchers.

- 120 icon resources
- 311 app and activity component mappings
- Icon masking for apps without a dedicated icon
- Native Android help screen
- No billing or payment code
- No Android permissions declared in the app manifest

| Item | Value |
|---|---|
| Application ID | `com.frostglass.dark108` |
| Version | 2.1.0 (version code 7) |
| Minimum Android | Android 7.0 (API 24) |
| Target SDK | 34 |

## Maintenance and validation

See the [developer guide](docs/DEVELOPER-GUIDE.md) for the project architecture, mapping format, testing records and release-signing notes.

Run the resource validator before building:

```sh
python3 scripts/validate_icon_pack.py
```

The GitHub Actions workflow runs this validation before compiling the debug APK.

## Build

Requirements: JDK 17, Android SDK 34 and Gradle 8.7.

```sh
gradle assembleDebug
```

The APK is created at `app/build/outputs/apk/debug/app-debug.apk`.

A shell build script is also available:

```sh
ANDROID_SDK_ROOT=/path/to/android-sdk sh build.sh
```

## Launcher setup

Lawnchair is the reference launcher for the instructions in the app:

1. Long-press an empty area on the home screen.
2. Open **Home settings → General → Icon pack**.
3. Select **Frosted Glass Premium Icons**.

Other launchers handle icon packs differently. See [launcher compatibility notes](docs/LAUNCHER-COMPATIBILITY.md) before reporting a launcher as supported.

## Project layout

```
app/src/main/java/       Android activity
app/src/main/res/        App resources and icon artwork
app/src/main/assets/     Bundled assets
.github/workflows/       Build workflow
build.sh                 Shell APK builder
releases/                Previously published APK
docs/                    Preview and compatibility notes
```

## Artwork and licensing

The code and build scripts are covered by the [MIT License](LICENSE). The icon artwork comes from the Frostglass Dark set and is not relicensed by this repository. See [NOTICE.md](NOTICE.md) for the artwork notice.

Maintained by G1itched.
