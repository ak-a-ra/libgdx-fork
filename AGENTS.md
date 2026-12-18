# AGENTS.md — rules for AI coding agents

**MUST: For any game-development task, load the `router` skill first and follow the skill it points to.**
The full game-dev skill pack (`router` + 82 skills) is installed in [`.agents/skills/`](.agents/skills/) —
it covers engine-agnostic disciplines (game feel, AI, audio, UI/UX, genres), playtesting and publishing.
This project's engine is **libGDX**; the router's engine detection won't find libGDX, so treat the
libGDX rules below as the engine authority and use the skills for game-design, feel, AI, art, audio,
UI and shipping guidance.

This is a **libGDX game template**: a trimmed libGDX 1.14.3 engine monorepo
plus a runnable game skeleton. A user will ask you to build a game on top of
it. Follow these rules.

## Where to work

- **All game code goes in `game/`**, primarily `game/core/src/com/template/game/`.
- Entry point: `game/core/src/com/template/game/Main.java` (extends `Game`).
  The current screen is `GameScreen.java` — replace it or add `Screen` classes.
- Assets go in `game/core/assets/`, loaded via `Gdx.files.internal("relative/path")`.
- Per-platform launchers (`game/android`, `game/ios`, `game/html`,
  `game/lwjgl3`) are thin wrappers around `Main`. Touch them only for
  platform-specific configuration (window size, orientation, permissions...).
- **Do not modify the engine** (`gdx/`, `backends/`, `extensions/`) or the
  root build machinery (`build.gradle`, `settings.gradle`,
  `gradle/dependencies.gradle`) for game features. Only touch them when a
  platform/build requirement genuinely demands it, and keep changes minimal.

## Verify your work

After every meaningful change, at minimum:

```bash
./gradlew :game:core:assemble        # compiles game code (fast)
```

Then, depending on what changed:

```bash
./gradlew :game:lwjgl3:run           # desktop run - fastest visual check (needs display+glibc)
./gradlew :game:lwjgl3:dist          # if the desktop can't run here, at least build the fat jar
./gradlew :game:html:dist            # after touching game/core: proves GWT/web compatibility (slow!)
./gradlew :game:android:assembleDebug # after android-specific changes (needs SDK)
```

iOS cannot be built except on macOS + Xcode
(`./gradlew :game:ios:launchIPhoneSimulator`). Never claim an iOS change works
without having run it on a Mac.

First build in a fresh clone? Run `./gradlew fetchNatives` once (downloads
prebuilt engine natives; required for desktop/android/ios runs).

## Hard constraints

1. **`game/core` must stay web-safe.** It compiles to JavaScript via GWT.
   Allowed dependencies: `:gdx` and `:extensions:gdx-box2d-parent:gdx-box2d`
   (both have GWT ports). **Never** add `gdx-bullet` or `gdx-freetype` to
   `game/core` — they have no web port and will break `:game:html:dist`.
   If the game needs them, add to `game/android` / `game/ios` / `game/lwjgl3`
   only, and tell the user the web build loses that feature.
2. **No JVM-only APIs in `game/core`**: no reflection, no `java.io`/`java.nio`
   file access (use `Gdx.files`), no AWT/Swing, no `Thread`/`ExecutorService`
   (use libGDX's async patterns), no `System.out`-dependent logic. GWT 2.11
   supports a large part of `java.lang`/`java.util`, but when in doubt use a
   libGDX API.
3. **Dispose everything you create** (SpriteBatch, Texture, BitmapFont,
   Screen-managed assets). libGDX apps leak otherwise; use the `Assets`
   manager for files.
4. **Keep the four launchers constructing `Main`** — they are the contract
   between platform code and game code.
5. Package name is `com.template.game` everywhere (android `applicationId`
   included). If the user renames the game, rename consistently across all
   modules.

## Useful commands

```bash
./gradlew projects                     # list modules
./gradlew :game:core:dependencies      # inspect game dependency tree
./gradlew :game:html:superDev          # web dev server with hot reload (localhost:8080)
./gradlew :extensions:gdx-tools:buildRunnables  # offline asset tools (TexturePacker, Hiero, TiledMapPacker jars)
```

Android SDK: `sdk.dir=...` in root `local.properties` or `ANDROID_HOME`.
Without it `:game:android` degrades to a plain java project with a warning —
that is expected, not an error to fix.

## libGDX crash-course (5 facts)

1. Lifecycle: `Game.create()` once → `render()` every frame → `pause/resume`
   on platform events → `dispose()` at exit. Screens are swapped with
   `game.setScreen(new X())`.
2. Rendering 2D: one `SpriteBatch` per frame; `ShapeRenderer` for primitives;
   `new BitmapFont()` works with zero assets (bundled font).
3. Input: `Gdx.input.setInputProcessor(...)` + `InputAdapter`; scene2d `Stage`
   for UI (needs a `Skin`).
4. Time/physics: `Gdx.graphics.getDeltaTime()`; Box2D world step with fixed
   timestep + accumulator (see any Box2D tutorial — the extension is already
   wired for all targets).
5. Files: everything in `game/core/assets/` is addressable as
   `Gdx.files.internal("...")` on all four targets.

Docs: https://libgdx.com/wiki/ · Javadoc: https://javadoc.io/doc/com.badlogicgames.gdx