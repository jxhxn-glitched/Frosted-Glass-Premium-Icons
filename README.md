# Frosted HD Dark 2 IconPack

A dark frosted-glass icon pack for Android. This repository contains the app source, icon resources, launcher mappings, and build files.

![Icon pack preview](docs/preview.png)

## Contents

- 120 icons in `app/src/main/res/drawable-nodpi/`
- 311 app and activity mappings
- Icon masking for apps that do not have a dedicated icon
- An intro screen with instructions for applying the pack
- No declared Android permissions, network access, ads, or analytics

| Detail | Value |
|---|---|
| Package | `com.frostglass.dark108` |
| Version | 2.0.4 (version code 6) |
| Minimum Android | Android 7.0 (API 24) |
| Target SDK | 34 |
| APK size | 9.41 MiB |

## Download and install

Download **Frosted HD Dark 2 IconPack from G1itched.apk** from the repository's [Releases](../../releases) page or the `releases/` directory.

Open the APK on your Android device and install it. Android may ask you to allow installation from the app you used to download the file. Open the icon pack once installation is complete to view its instructions.

## Applying the icons

### Lawnchair

1. Long-press an empty area on the home screen.
2. Open **Home settings → General → Icon pack**.
3. Choose **Frosted HD Dark 2 IconPack**.

To change one icon, long-press the app, choose **Edit**, tap its icon, and select the pack.

### Other launchers

The manifest includes intent filters for several launcher icon-pack formats. Launcher support varies: some launchers can apply the pack directly, some require a manual icon-picker step, and some do not support third-party icon packs. See [Launcher compatibility](docs/LAUNCHER-COMPATIBILITY.md) for the current list and notes.

Lawnchair is the launcher used as the main reference during testing.

## Build from source

### Gradle

The Gradle build uses JDK 17, Android SDK 34, and Gradle 8.7.

```sh
gradle assembleDebug
```

The debug APK is written to:

```
app/build/outputs/apk/debug/app-debug.apk
```

The workflow in `.github/workflows/build.yml` also runs a debug build on pushes and uploads the result as a GitHub Actions artifact.

### Shell build

A separate build script is provided for environments where a Gradle build is not being used. It calls Android build tools directly.

Required tools include `aapt2`, `d8`, `apksigner`, `javac`, `keytool`, and `python3`.

```sh
ANDROID_SDK_ROOT=/path/to/android-sdk sh build.sh
```

The generated APK is placed in the `build/` directory. If `debug.keystore` is not present in the repository root, the script creates one. A newly generated key will not match an existing installation's signing key, so Android may not accept it as an update.

## APK signing

The APK currently published in this repository is signed with an Android debug certificate. Its SHA-256 certificate fingerprint is:

```
FA:E3:21:C8:6E:59:AE:9D:0F:7F:19:A2:AE:2F:56:AF:97:CD:9F:2C:2F:AA:74:25:69:0B:56:11:D2:25:CA:90
```

This key is suitable for testing and sideloading, not Play Store distribution. Keep the signing keystore private and backed up if you plan to publish updates. Android requires updates to be signed with the same key as the installed app.

Keystore files are excluded from Git.

## Repository layout

```
app/                                  Android application source
app/src/main/res/drawable-nodpi/      Icon artwork and mask layers
app/src/main/res/xml/appfilter.xml    Launcher component mappings
app/src/main/assets/appfilter.xml    Asset copy of the mappings
.github/workflows/build.yml           GitHub Actions build workflow
build.sh, zipalign.py                 Shell build tools
releases/                             APK and checksum
docs/                                 Preview and launcher compatibility notes
```

## Credits and licensing

The project is maintained by **G1itched** and uses artwork from the **Frostglass Dark** icon set.

The [MIT License](LICENSE) applies to the source code, build scripts, and documentation in this repository. It does not change the licensing of the icon artwork. See [NOTICE.md](NOTICE.md) for the artwork notice.
