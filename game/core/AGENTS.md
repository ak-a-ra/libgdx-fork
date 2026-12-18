# AGENTS.md — game/core (game logic + assets)

Part of the DOX tree; parent is `game/AGENTS.md` (+ root `AGENTS.md`/`DOX.md`).
The heart of the game: everything platform-independent lives here so all four
launchers share the exact same code. Compiled for **all** targets including
web (GWT) — that drives every rule below.

## Purpose

- `src/com/template/game/` — all game logic. `Main.java` extends `Game` (the
  single entry point every launcher constructs); `GameScreen.java` is the
  current demo `Screen`.
- `assets/` — images/audio/fonts, loaded with `Gdx.files.internal("path")`
  (relative to `assets/`, no leading slash). Currently empty (`.gitkeep`).
- `res/com/template/TemplateCore.gwt.xml` — exposes `src/.../game/**` to the
  GWT compilation via `<source path="game"/>`.

## Ownership

- Owned here: game source, assets, the core GWT module and `build.gradle`
  dependency list.
- Owned by `game/AGENTS.md`: launchers, platform config, per-module build
  wiring. Owned by root: engine + root build machinery.

## Local Contracts

- **Web-safe (GWT) — hard constraints:**
  - Dependencies are `:gdx` + `:extensions:gdx-box2d-parent:gdx-box2d` only
    (both have GWT ports). Never add `gdx-bullet`/`gdx-freetype` here (no web
    port) — put them in the android/ios/lwjgl3 modules and tell the user the
    web build loses the feature.
  - No JVM-only APIs: no reflection, no `java.io`/`java.nio` (use `Gdx.files`),
    no AWT/Swing, no `Thread`/`ExecutorService`. When in doubt, use a libGDX
    API — they have GWT implementations.
- **Dispose everything you create** (SpriteBatch, Texture, BitmapFont,
  ShapeRenderer, loaded assets). Use the `Assets` manager for files.
- `Main` extends `Game`; screens are swappable via `setScreen`. Keep `Main` the
  single entry point the launchers construct.
- Package `com.template.game` for all game code.

## Work Guidance

- New screens: implement `com.badlogic.gdx.Screen`, construct in
  `Main.create()` (or switch at runtime with `setScreen`). Follow the
  `GameScreen` pattern: `ScreenUtils.clear` → draw → `dispose` owned objects.
- Drawing/text: `SpriteBatch` (textures), `ShapeRenderer` (primitives, no
  assets), `new BitmapFont()` (engine-bundled font, no asset file), scene2d
  (`com.badlogic.gdx.scenes.scene2d`) for UI. Physics: Box2D
  (`com.badlogic.gdx.physics.box2d`), already wired for all four targets.
- Assets: drop files under `assets/`, load via `Gdx.files.internal(...)`. All
  four targets pick them up automatically (web copies them at GWT compile time
  through `gdx.assetpath`).
- Time via `Gdx.graphics.getDeltaTime()`; input via `Gdx.input`; files via
  `Gdx.files`.
- If a change alters the launcher↔game contract, adds a platform dependency, or
  renames the package, update `game/AGENTS.md` too.

## Verification

- `./gradlew :game:core:assemble` — fast compile check; run after every
  meaningful change.
- `./gradlew :game:html:dist` — proves GWT/web compatibility; run after
  touching `game/core` (slow, ~minutes, 1 GB heap; first run is normal).
- `./gradlew :game:lwjgl3:run` — visual check.

## Child DOX Index

- None. `src/com/template/game/` is covered by this doc. Add a child here only
  if the game grows distinct sub-domains (e.g. separate `ui/`, `physics/`,
  `net/` packages) that each need their own rules.