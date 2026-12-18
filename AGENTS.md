# AGENTS.md — rules for AI coding agents

**MUST: For any game-development task, load the `router` skill first and follow the skill it points to.**
The pack (`router` + 82 skills) lives in [`.agents/skills/`](.agents/skills/). The router does not
detect libGDX — the rules below and README.md are the engine authority.

@DOX.md

This is a **libGDX 1.14.3 game template**: trimmed engine monorepo + runnable game skeleton
(`game/`). Build commands, asset workflow and pitfalls: [README.md](README.md).

## Where to work

- All game code: `game/core/src/com/template/game/` — entry `Main.java` (extends `Game`),
  screens swappable via `setScreen`; `GameScreen.java` is the current one. Assets: `game/core/assets/`.
- Platform launchers (`game/android|ios|html|lwjgl3`) are thin wrappers around `Main`;
  touch only for platform config.
- **Do not modify the engine** (`gdx/`, `backends/`, `extensions/`) or root build machinery
  (`build.gradle`, `settings.gradle`, `gradle/dependencies.gradle`) for game features.

## Verify

- After every meaningful change: `./gradlew :game:core:assemble` (fast).
- After touching `game/core`: `./gradlew :game:html:dist` — proves GWT/web compatibility (slow).
- Visual check: `./gradlew :game:lwjgl3:run` (or `:game:lwjgl3:dist` if it can't run here).
- iOS needs macOS + Xcode; never claim an iOS change works without running it on a Mac.
- Fresh clone: `./gradlew fetchNatives` once before desktop/android/ios builds.
- No Android SDK? `:game:android` degrades to a plain java project with a warning — expected, not an error.

## Hard constraints

1. **`game/core` must stay web-safe (GWT):** deps are `:gdx` + `:extensions:gdx-box2d-parent:gdx-box2d`
   only. Never add `gdx-bullet`/`gdx-freetype` there (no web port) — put them in the
   android/ios/lwjgl3 modules instead and tell the user the web build loses the feature.
2. **No JVM-only APIs in `game/core`:** no reflection, `java.io`/`java.nio` (use `Gdx.files`),
   AWT/Swing, `Thread`/`ExecutorService`. When in doubt, use a libGDX API.
3. **Dispose everything you create** (SpriteBatch, Texture, BitmapFont, assets); use the
   `Assets` manager for files.
4. **The four launchers keep constructing `Main`** — the platform↔game contract.
5. Package `com.template.game` everywhere (incl. android `applicationId`); rename consistently
   across all modules if the game is renamed.

Docs: https://libgdx.com/wiki/ · Javadoc: https://javadoc.io/doc/com.badlogicgames.gdx