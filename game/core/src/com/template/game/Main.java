package com.template.game;

import com.badlogic.gdx.Game;

/**
 * Entry point of the game. Every platform launcher creates this class and hands
 * it to its libGDX backend:
 *
 * <ul>
 * <li>desktop: {@code game/lwjgl3} - Lwjgl3Launcher</li>
 * <li>android: {@code game/android} - AndroidLauncher</li>
 * <li>iOS: {@code game/ios} - IOSLauncher</li>
 * <li>web: {@code game/html} - client/HtmlLauncher</li>
 * </ul>
 *
 * libGDX lifecycle: {@link #create()} runs once at startup, {@link #render()}
 * runs every frame, then pause/resume/dispose follow what the platform does
 * (app backgrounded, window closed, ...).
 */
public class Main extends Game {
	@Override
	public void create () {
		setScreen(new GameScreen());
	}

	@Override
	public void render () {
		// super.render() forwards to the current Screen's render()
		super.render();
	}

	@Override
	public void dispose () {
		super.dispose();
	}
}