package com.template.game;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;

/**
 * Desktop entry point (Windows/Linux/macOS). Not a shipping target - it exists
 * so you can iterate in seconds instead of rebuilding an APK or a browser page:
 * {@code ./gradlew :game:lwjgl3:run}
 */
public class Lwjgl3Launcher {
	public static void main (String[] args) {
		Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
		config.setTitle("libGDX Game Template");
		config.setWindowedMode(960, 540);
		new Lwjgl3Application(new Main(), config);
	}
}