# libGDX Game Template

A ready-to-run **game template** built on a trimmed monorepo of the
[libGDX](https://libgdx.com) engine (v1.14.3 source). One codebase ships to
**Android, iOS and the web**, with a desktop target for fast iteration.

> **AI agents / first time here?** Read [AGENTS.md](AGENTS.md) first.
> Short version: **your game lives in [`game/`](game/)** — start at
> `game/core/src/com/template/game/Main.java`. Everything else in this repo is
> the engine and build machinery; you almost never need to touch it.

## What is libGDX?

libGDX is a mature, cross-platform Java game development framework based on
OpenGL (ES). One Java codebase runs on desktop, Android, iOS and browsers
(compiled to JavaScript by GWT). Core concepts you will use constantly:

- **`ApplicationListener` / `Game` / `Screen`** — the game lifecycle. Your game
  extends `Game`; each "view" (menu, level, game over) is a `Screen`.
- **`SpriteBatch`** — draws 2D textures/quads.
- **`ShapeRenderer`** — draws primitives (lines, rects, circles) without assets.
- **`com.badlogic.gdx.graphics.g2d.BitmapFont`** — text. `new BitmapFont()`
  uses the font bundled with the engine, no asset file needed.
- **scene2d** (`com.badlogic.gdx.scenes.scene2d`) — UI toolkit: Stage, actors,
  skins, buttons.
- **`Assets` manager** (`com.badlogic.gdx.assets`) — loads/disposes image,
  audio, font, tilemap and other asset files.
- **`Gdx` statics** — `Gdx.app`, `Gdx.graphics`, `Gdx.input`, `Gdx.files`,
  `Gdx.audio`. Time via `Gdx.graphics.getDeltaTime()`.
- **Box2D** (`com.badlogic.gdx.physics.box2d`) — 2D rigid body physics,
  included and wired for all four targets.

Javadoc: https://javadoc.io/doc/com.badlogicgames.gdx — wiki: https://libgdx.com/wiki/

## Where the game starts

```
game/
├── core/                  ← ALL game logic and assets live here
│   ├── src/com/template/game/
│   │   ├── Main.java          ← entry point (extends Game), created by every launcher
│   │   └── GameScreen.java    ← the demo screen — replace/extend with your game
│   └── assets/                ← put images/audio/fonts here (Gdx.files.internal("name.png"))
├── android/               ← AndroidLauncher + AndroidManifest + app icon (APK)
├── ios/                   ← IOSLauncher + Info.plist + icons (iOS app, macOS only)
├── html/                  ← GWT web target: HtmlLauncher, .gwt.xml module, webapp/
└── lwjgl3/                ← desktop launcher for fast iteration (not a shipping target)
```

The four launchers are thin wrappers: each one constructs `Main` and hands it
to its platform backend. **Write your game in `game/core` once** and it runs
everywhere.

## Build & run

Prerequisites: **JDK 17–21** (this repo is verified on 21), and once per clone:

```bash
./gradlew fetchNatives    # downloads prebuilt engine natives (~330 MB) - needed for
                          # desktop/android/ios runs; web-only work can skip it
```

| Target | Command | Notes |
|---|---|---|
| Desktop (dev) | `./gradlew :game:lwjgl3:run` | Fastest loop; seconds to see changes |
| Desktop jar | `./gradlew :game:lwjgl3:dist` | Fat jar in `game/lwjgl3/build/libs/` |
| Web (dev, hot reload) | `./gradlew :game:html:superDev` | Opens http://localhost:8080 |
| Web (static build) | `./gradlew :game:html:dist` | Deployable site in `game/html/build/dist/` |
| Android (debug APK) | `./gradlew :game:android:assembleDebug` | APK in `game/android/build/outputs/apk/debug/` |
| Android (install) | `./gradlew :game:android:installDebug` | Needs a device/emulator via adb |
| iOS (simulator) | `./gradlew :game:ios:launchIPhoneSimulator` | **macOS + Xcode only** |
| iOS (IPA) | `./gradlew :game:ios:createIPA` | macOS + Xcode + signing |

Android SDK: put `sdk.dir=<path>` in `local.properties` (repo root) or export
`ANDROID_HOME`. Without an SDK the `:game:android` module degrades to a plain
java project so the rest of the build keeps working (it prints a warning).

## Adding assets

1. Drop files into `game/core/assets/` (e.g. `assets/images/player.png`).
2. Load with `Gdx.files.internal("images/player.png")` — the path is relative
   to `assets/`, no leading slash.
3. All four targets pick the assets up automatically:
   - desktop: assets are on the classpath,
   - android/ios: assets are packaged into the app,
   - web: the GWT preloader copies `game/core/assets` into the web output at
     compile time (see `gdx.assetpath` in `game/html/res/com/template/game/TemplateGame.gwt.xml`).

## Extensions in this repo

| Extension | Use | Web (GWT)? |
|---|---|---|
| `gdx-box2d` | 2D physics | ✅ (already a `game/core` dependency) |
| `gdx-bullet` | 3D physics | ❌ no GWT port — android/ios/desktop only |
| `gdx-freetype` | dynamic/TrueType fonts | ❌ no GWT port |
| `gdx-tools` | offline asset processing (texture packers, Tiled export) | n/a (dev tool) |
| `gdx-lwjgl3-angle` | desktop GL-over-ANGLE emulation | n/a (desktop only) |

⚠️ `game/core` is compiled for **all** targets including web. Only add
bullet/freetype there if you drop the web target — otherwise add them to
`game/android`, `game/ios` or `game/lwjgl3` individually (android natives are
already extracted for all four extensions; see `copyAndroidNatives` in
`game/android/build.gradle`).

## Pitfalls (read before debugging weird errors)

- **GWT/web restrictions**: code in `game/core` compiles to JavaScript. Avoid
  reflection, `java.io`, AWT/Swing, raw threads and other JVM-only APIs. Stick
  to libGDX APIs (`Gdx.files`, `Gdx.net`, ...) — they have GWT implementations.
- **GWT compile is slow and memory hungry** (build sets 1 GB heap). First
  `dist`/`superDev` run can take minutes. That is normal.
- **iOS needs macOS + Xcode.** On Linux/Windows the `:game:ios` module still
  configures and compiles its Java, but launching/packaging does not work.
  iOS natives come from `./gradlew fetchNatives` (jnigen packages them into
  `gdx/build/jnigen/libs/`); building natives *from source* needs macOS.
- **Missing natives** ("UnsatisfiedLinkError" / "can't find libGDX object
  file"): run `./gradlew fetchNatives` once per clone.
- **First build is slow**: Gradle 9.9.3 + dependencies download on first run.
- **Termux/Android hosts**: desktop runs need a glibc environment (LWJGL3
  natives are glibc builds); `:game:lwjgl3:dist` and the web/android targets
  work fine without one.

## Repository layout (the engine part)

This repo is a trimmed fork of the libGDX engine (Apache 2.0, v1.14.3). The
game template modules sit next to the engine sources:

```
gdx/                       ← engine core API (com.badlogic.gdx.*)
backends/
  gdx-backend-android      ← Android backend
  gdx-backend-robovm       ← iOS backend (RoboVM)
  gdx-backend-gwt          ← web backend (GWT)
  gdx-backend-lwjgl3       ← desktop backend
  gdx-backend-lwjgl        ← legacy desktop backend (kept for gdx-tools)
  gdx-backend-headless     ← headless backend (server-side/tests)
extensions/                ← gdx-box2d, gdx-bullet, gdx-freetype, gdx-tools, gdx-lwjgl3-angle
game/                      ← ★ YOUR GAME (template modules) ★
gradle/dependencies.gradle ← version catalog used by all build files
```

Engine changes are allowed but discouraged for game work — prefer doing
everything in `game/`. The engine's own test suite, CI workflows and Maven
publishing machinery were removed from this fork; upstream lives at
https://github.com/libgdx/libgdx.

## License

libGDX engine: Apache License 2.0 (see `LICENSE`, `AUTHORS`, `THIRDPARTY`).
Your game code: whatever you want — the template imposes no license.