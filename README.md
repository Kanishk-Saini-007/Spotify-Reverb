# Spotify Reverb

A UI recreation and redesign of the Spotify mobile app, built natively in **Kotlin + Jetpack Compose** for **ADC Task 2**.

The app is fully offline: no network calls, no accounts, no backend. Every list you see is hardcoded sample data, and all cover art is drawn in code from gradients, so there are no image assets to download.

## What it does

- **Home** - a "Continue listening" hero card with live progress, filter chips, a "Jump back in" row and a "Made for you" grid.
- **Now Playing** - full-screen player with artwork, progress, transport controls and an "Up next" queue.
- **Library** - your playlists and artists, with a per-row play button and a downloads badge.
- **Search** - search field and a browse-all genre grid.
- **Profile** - account summary and settings rows.
- A floating now-playing dock sits above the bottom navigation on every screen, so playback stays one tap away.

## Before and after

| | Spotify (before) | Spotify Reverb (after) |
|---|---|---|
| **Layout** | Flat rows and tiles edge to edge, sections stacked with little separation | Content grouped into cards with 16-20dp radii, clear section headers with a "See all" action, and a hero card for whatever is playing |
| **Colour** | Spotify green used on almost every control, flat `#121212` background | One accent (neon lime `#C8FF3D`) used only on things you can play or that are playing, on a near-black `#0A0B0D` base with `#14161A` surfaces |
| **Typography** | One heavy display size plus small labels, little contrast between levels | Four deliberate steps (26 / 22 / 15 / 12 / 9.5sp) with letter-spaced uppercase eyebrows, so the eye always knows what to read first |
| **Navigation** | Bottom nav plus a mini player bar; most controls sit at the top of the screen | Bottom nav with an always-visible label and an active dot, plus a floating now-playing capsule dock - every primary action sits in the bottom third of the screen, within thumb reach |
| **Features** | Mini player without context; queue hidden behind a separate screen | Dock with an equaliser indicator, "Up next" panel on the player, per-row play buttons, a downloads badge, and an offline filter chip |

## Screenshots

Captured from a Pixel 7 emulator (API 37.2) running the app built from this project.

| | |
|:---:|:---:|
| ![Home screen running in the emulator](screenshots/emulator-home.jpg) | ![Now Playing screen in the emulator](screenshots/emulator-now-playing.jpg) |
| **Home** - hero card, filter chips, Jump back in, Made for you, dock and bottom nav | **Now Playing** - artwork, lime progress, transport controls, Up next queue |
| ![HomeScreen.kt in the editor with the running app beside it](screenshots/android-studio-home-screen.jpg) | ![LibraryScreen.kt in the editor with the running app beside it](screenshots/android-studio-library-screen.jpg) |
| **HomeScreen.kt** in the editor, app running beside it | **LibraryScreen.kt** in the editor, app running beside it |

## Running it

1. Open the project folder in Android Studio (JDK 17 or newer).
2. Let Gradle sync finish.
3. Pick a device or start an emulator, then press **Run**.

Or from a terminal:

```bash
./gradlew assembleDebug
```

The debug APK lands in `app/build/outputs/apk/debug/app-debug.apk`.

Built with AGP 8.2.2, Kotlin 1.9.0, Compose BOM 2023.10.01, `compileSdk` 34, `minSdk` 24.

## Notes

- All artists, playlists and track names are fictional sample data.
- Package name: `com.example.spotifyreverb`.
