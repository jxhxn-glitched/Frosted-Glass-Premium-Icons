# Launcher compatibility

This document distinguishes launcher formats declared by the APK from launchers that have actually been tested with this project.

## Important status

The manifest advertises several launcher theme and icon-picker intent actions. These declarations help compatible launchers discover an icon pack, but they do not prove that every launcher using a similar action can apply this pack correctly.

**One user-reported manual smoke test has been recorded below.** It does not establish broad compatibility or verify every declared launcher.

## Declared launcher actions

The Android manifest currently includes intent filters for the following launcher integrations:

| Declared action or format | Launcher examples associated with the action |
| --- | --- |
| `org.adw.launcher.THEMES` and ADW icon picker | ADW-compatible icon-pack pickers; compatibility must be checked per launcher |
| `com.novalauncher.THEME` | Nova Launcher |
| `com.anddoes.launcher.THEME` | Apex Launcher |
| `com.gau.go.launcherex.theme` | GO Launcher EX |
| `com.zeroteam.zerolauncher.theme` | Zero Launcher |
| `com.dlto.atom.launcher.THEME` | Atom Launcher |
| `com.tsf.shell.themes` | TSF Shell |
| `ginlemon.smartlauncher.THEMES` | Smart Launcher |
| `com.sonymobile.home.ICON_PACK` | Sony Xperia Home |
| `one.zagura.IonLauncher.ICON_PACK` | Ion Launcher |
| `app.mlauncher.THEME` and `APPLY_ICONS` | mLauncher |
| `home.solo.launcher.free.THEMES` and `ACTION_ICON` | Solo Launcher |
| `ch.deletescape.lawnchair.ICONPACK` | Lawnchair Legacy |
| `com.motorola.launcher.ACTION_ICON_PACK` | Motorola launcher |
| `com.vivid.launcher.theme` | V Launcher |
| `com.gridappsinc.launcher.theme.apk_action` | Nine Launcher |
| `com.phonemetra.turbo.launcher.icons.ACTION_PICK_ICON` | Turbo Launcher |
| `jp.co.a_tm.android.launcher.icons.ACTION_PICK_ICON` | +HOME |
| `net.oneplus.launcher.icons.ACTION_PICK_ICON` | OnePlus launcher icon picker |
| `com.spocky.projengmenu.icons.ACTION_PICK_ICON` | Projectivy launcher icon picker |

These are manifest declarations, not a statement that each launcher version is currently available or compatible.

## How to record a verified test

For each real test, add a row with:

| Field | Required information |
| --- | --- |
| Device | Manufacturer and model |
| Android | Android version and build |
| Launcher | Exact launcher name and version |
| Discovery | Whether the icon pack appeared in the picker |
| Mapping | Whether at least one mapped app received the intended icon |
| Masking | Whether an unmapped app received the fallback mask, if supported |
| Result | Pass, partial, or fail |
| Evidence | Screenshot and date of test |

Do not mark a launcher as tested based only on its intent filter or on another icon pack's compatibility list.

## User-reported manual smoke test — 30 December 2026

The maintainer reported installing and opening the development APK, then applying the icon pack to an Android home screen. A supplied screenshot shows frosted-glass icons applied, including dock icons. The exact device model, Android build, launcher version, and app-by-app coverage were not recorded. Treat this as a successful initial smoke test only; it is not independent verification of all 120 icons or all fallback masks.

| Check | Reported result |
| --- | --- |
| APK installed and app opened | Pass |
| Icon pack applied to home screen | Pass; screenshot supplied |
| Individual check of all 120 icons | Not performed |
| Full fallback-mask coverage | Not independently verified |
| Other launchers | Not tested in this record |

## Current development baseline

- The manifest contains 22 intent filters.
- The appfilter contains 311 component mappings.
- The icon artwork includes masking resources.
- The app includes Lawnchair application instructions.
- This development branch has not yet completed a real-device launcher test cycle.
