# AGENTS.md — game/ (game template boundary)

Part of the DOX tree; parent is the root `AGENTS.md` (+ `DOX.md` rules).
All game development happens under this boundary. The engine (`gdx/`,
`backends/`, `extensions/`) and root build machinery are owned by the root
rail — never modify them for game features.

## Purpose

- The runnable game: `core/` holds all platform-independent logic and assets;
  `android/`, `ios/`, `html/`, `lwjgl3/` are thin platform launcher modules.
- One codebase ships to Android, iOS and web (GWT), plus desktop (lwjgl3) for
  fast iteration.

## Ownership

- Owned here: `core/**` (see `core/AGENTS.md`), the four launchers, each
  module's `build.gradle`, `android/AndroidManifest.xml`,
  `ios/Info.plist.xml` + `ios/data/`, `html/webapp/`, both `.gwt.xml` modules.
- Owned by root (no child doc): engine directories, root build machinery,
  `.agents/skills/`.

## Local Contracts

- **All four launchers construct `com.template.game.Main`** and hand it to
  their backend — the platform↔game contract. Keep it intact:

  | Launcher | Module | Entry class | Run |
  |---|---|---|---|
  | Desktop (dev, not shipping) | `lwjgl3` | `com.template.game.Lwjgl3Launcher` | `./gradlew :game:lwjgl3:run` |
  | Android | `android` | `com.template.game.AndroidLauncher` | `./gradlew :game:android:installDebug` |
  | iOS | `ios` | `com.template.game.IOSLauncher` | `./gradlew :game:ios:launchIPhoneSimulator` |
  | Web | `html` | `com.template.game.client.HtmlLauncher` | `./gradlew :game:html:superDev` |

- Launchers are thin wrappers: change them only for platform configuration
  (window size/title, manifest, plist, GWT module), never for game logic.
- Package `com.template.game` everywhere, including the Android
  `applicationId`. Rename consistently across all modules if the game is
  renamed (also `group`/`TemplateCore`/`TemplateGame` GWT module names).
- `core/` must stay GWT/web-safe — hard constraints live in `core/AGENTS.md`.

## Work Guidance

- Add game logic and assets in `core/` (see `core/AGENTS.md`); touch launchers
  only for platform config.
- Platform caveats:
  - **iOS** needs macOS + Xcode; never claim an iOS change works without
    running it on a Mac. On other hosts `:game:ios` still compiles its Java.
  - **Android** without an SDK degrades `:game:android` to a plain java project
    with a warning — expected, not an error. Natives are extracted per-ABI by
    the `copyAndroidNatives` task in `android/build.gradle`.
  - **Web** compiles `core/` to JavaScript via GWT (slow, 1 GB heap; minutes on
    first run). `gdx.assetpath` in `TemplateGame.gwt.xml` preloads
    `core/assets` into the web output.
- No JVM-only extensions (gdx-bullet/gdx-freetype) in `core/`; add them to
  android/ios/lwjgl3 individually and tell the user the web build loses the
  feature.

## Verification

- After every meaningful change: `./gradlew :game:core:assemble` (fast).
- After touching `game/core`: `./gradlew :game:html:dist` (GWT/web proof, slow).
- Visual check: `./gradlew :game:lwjgl3:run` (or `:game:lwjgl3:dist`).
- Fresh clone: `./gradlew fetchNatives` once before desktop/android/ios builds.

## Child DOX Index

- `core/AGENTS.md` — the GWT-safe game module: all game logic and assets, the
  Main/GameScreen contract, dispose + no-JVM-API hard constraints, asset
  workflow, core verification commands.