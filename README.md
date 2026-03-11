IMPORTANT — PLEASE READ

I am not affiliated with BlushCrunch Studio; this is a personal project inspired by their game.

# Welcome to Dandy's Terminal

This is a fan-made simulation game in which you choose a toon to be put to the test. The toon you choose must reach a target floor to escape the many encounters. Every move is shown in the terminal and the simulation continues until the toon either dies or escapes.

Toons have stats (similar to the original game). You can add or change stats and create new toons (canon or fan-made) by editing the `toons.txt` file.

## How it works

Run the program using the ```make``` command and select a character by entering its number (a list of available toons is shown at startup). Then watch the simulation proceed automatically.

This was one of my early Java projects (tested with OpenJDK 24.0.1).

## Technical overview

### Design patterns used

- **Strategy / Command** — `Encounter` interface + `Map<Integer, Encounter>` dispatch
    - Benefit: removes a large switch and makes each encounter pluggable; easier to add, replace, and test handlers.

- **Factory** — `ToonFactory.createFromLine(...)`
    - Benefit: centralizes parsing and construction logic and isolates input validation.

- **State Object** — `TurnContext`
    - Benefit: groups per-run state (turn, `dandyToken`, `resolute`, audio clip, etc.), simplifying method signatures and sharing state between handlers.

- **Singleton** — `SoundPlayer.getInstance()`
    - Benefit: provides a single coordinated audio player instance and avoids passing the player everywhere.

- **Utility / Facade** — `AudioUtils` and `TerminalHelpers` (static helpers)
    - Benefit: encapsulate low-level actions (play/stop audio, pause, heal clamp, clear screen) so the core game logic stays concise.

- **Registry** — the `handlers` map that registers encounter functions
    - Benefit: decouples lookup from implementation and enables runtime registration and easier refactoring.

Per-encounter handlers were moved to `EncounterHandlers`, improving separation of concerns and making `DandyTerminal` an orchestrator. `ToonInfo` enforces attribute clamping (1–5) and tracks alive state.

Note: audio handling mixes synchronous and asynchronous approaches (blocking `SoundPlayer.playSound` vs. non-blocking `AudioUtils.playAudio`). This is pragmatic but could be standardized to be fully non-blocking.

### Synchronization & thread-safety

- `SoundPlayer.getInstance()` is synchronized for safe lazy initialization.
- Other shared state (fields in `TurnContext`, `Clip` references) is currently accessed only from the main thread, so no explicit synchronization is used. This is safe while the program runs single-threaded.

### External APIs used

**Java core APIs**

- `java.io.File` — locating audio and input files
- `java.util.Random` — randomness for encounters, tokens, and stat changes
- `java.util.Scanner` — reading the toons file and user input
- `java.lang.Thread.sleep` — pacing and delays (also used via `TerminalHelpers.pause`)
- `java.lang.ProcessBuilder` — `clear`/`cls` invocation in `TerminalUtils.clearScreen()`

**Java Sound API (`javax.sound.sampled`)**

- `AudioSystem.getAudioInputStream(File)` — open audio streams
- `AudioSystem.getClip()` and `Clip` — play audio; use `Clip.start()`, `Clip.stop()`, `Clip.loop()`, and `Clip.close()` to control playback
- `AudioInputStream` — source for `Clip.open`
- `LineListener` / `LineEvent` — used in `SoundPlayer` to detect when a clip stops

Usage notes in this project:

1. `AudioUtils.playAudio(...)` opens a `Clip`, starts looping, and returns the `Clip` immediately (non-blocking to the caller).
2. `SoundPlayer.playSound(...)` opens a `Clip` and then blocks the caller with a polling loop until playback finishes (blocking behavior).


