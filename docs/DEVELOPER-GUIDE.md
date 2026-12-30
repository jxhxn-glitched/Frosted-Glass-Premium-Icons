# Developer guide

This guide documents the current project structure and gives maintainers repeatable checks. It is not a claim that every launcher or device has been tested.

## What the app does

Frosted Glass Premium Icons is an Android icon pack. It contains PNG artwork and XML mappings that compatible launchers can read. The Android activity is a small help screen; it does not replace the launcher's icon rendering system.

The app is free. There are no paid tiers, subscriptions, in-app purchases or locked features.

## Main parts

- `app/src/main/AndroidManifest.xml`: declares the application activity and launcher/theme intent filters.
- `app/src/main/java/com/frostglass/dark108/MainActivity.java`: builds the native help screen.
- `app/src/main/res/drawable-nodpi/`: contains the icon PNG artwork.
- `app/src/main/res/xml/appfilter.xml`: Android resource copy of the icon mappings.
- `app/src/main/assets/appfilter.xml`: asset copy used by compatible icon-pack dashboards and launchers.
- `app/src/main/res/values/strings.xml`: user-visible application name.
- `app/build.gradle`: application ID, SDK levels and version.

## How an icon mapping works

A mapping connects an Android component to an image resource. For example:

```xml
<item
    component="ComponentInfo{com.example.app/com.example.app.MainActivity}"
    drawable="ic_example" />
```

The component identifies an activity. The drawable value refers to a resource named `ic_example`, normally stored as `ic_example.png` in `drawable-nodpi`.

The two appfilter files must remain identical. If a new icon is added, update both files and add the matching PNG.

## Manifest and launcher support

An intent filter advertises an action/category pair to a launcher. A declaration does not prove that the launcher works with this pack. Compatibility must be tested on the actual launcher version and device before it is described as verified.

## Validation

Run the repository's XML/artwork validator from the project root:

```sh
python3 scripts/validate_icon_pack.py
```

It checks that both appfilter files parse, that their contents match, that component mappings are unique, and that every mapped or masking drawable exists.

## Build

Requirements: JDK 17, Android SDK 34 and Gradle 8.7.

```sh
gradle assembleDebug
```

The debug APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

## Testing record

### User-reported manual test — 30 December 2026

The maintainer reported that the development APK installed and opened successfully on an Android phone. The maintainer also reported that the icon pack was applied to the home screen and that the visible frosted-glass icons appeared as expected. A supplied home-screen screenshot shows the pack applied, including dock icons.

- Device model and exact Android build: not recorded.
- Launcher name and exact version: not independently confirmed in the evidence.
- App installation and launch: reported successful.
- Home-screen icon application: reported successful; screenshot supplied.
- Individual verification of all 120 icons: not performed.
- Separate exhaustive test of fallback masking across unmapped apps: not performed.
- Result: initial manual smoke test passed, with the limitations above.

This is a user-reported test, not an independent lab test. Do not extend the result to other launchers or devices without further evidence.

For future device/launcher tests, note:
- Device model and Android version
- Launcher name and exact version
- Whether the pack appears in the launcher's icon-pack picker
- Whether mapped icons and fallback masking work
- Any issue and the steps to reproduce it

Do not mark a launcher as tested based only on its intent filter.

## AI-assisted development disclosure

AI tools may be used as development assistance. Maintainers should review generated changes, understand the behavior, run the checks and take responsibility for maintenance. Do not describe AI-assisted work as independently authored or claim tests that were not performed.

## Release and signing

Keep the same application ID for compatible upgrades. Android also requires an update to be signed with the same signing identity as the installed release. Do not generate a new signing key and assume it can update an existing installation. Keep private signing material out of Git.
