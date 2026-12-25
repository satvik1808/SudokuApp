# Sudoku

A Sudoku game for Android, written in Kotlin with Jetpack Compose. It makes its own puzzles on the phone, so it needs no internet connection.

## Features

- **Puzzles with one solution.** The generator fills a full grid, then removes numbers one at a time, putting back any whose removal would allow a second solution.
- **Four levels,** with an optional race against the clock:

| Level | Numbers removed (up to) | Time limit in timed mode |
|---|---|---|
| Easy | 36 | 10 min |
| Medium | 46 | 15 min |
| Hard | 52 | 20 min |
| Expert | 57 | 30 min |

- **Pencil notes, undo and pause,** plus three hints per game. Three mistakes end the game.
- **Haptics** for taps, right and wrong numbers, and a wave when you finish a row, column or box.
- **Theme builder** for the app and grid colours, with contrast warnings.
- **Statistics** for each level.

## Build it

You need Android Studio. The app runs on Android 8.0 (API 26) and later.

**Android Studio:** open this folder and press Run.

**Command line:** needs JDK 17 or later and the Android SDK.

```bash
./gradlew assembleDebug
```

The app is built to `app/build/outputs/apk/debug/app-debug.apk`.

## Where things are

Everything is under `app/src/main/java/com/sudoku/app/`.

| Path | What it does |
|---|---|
| `game/SudokuGenerator.kt` | Makes puzzles and checks they have one solution |
| `game/GameViewModel.kt` | Rules, timer, hints, undo and mistakes |
| `ui/screens/` | Home, game, statistics and theme builder |
| `ui/components/` | The grid and number pad |
| `HapticManager.kt` | Vibration patterns |
