package com.template.game.client;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.backends.gwt.GwtApplication;
import com.badlogic.gdx.backends.gwt.GwtApplicationConfiguration;
import com.template.game.Main;

/**
 * Web entry point. GWT compiles this class - and everything it can reach from
 * here - to JavaScript. That means all game code must stay GWT-compatible (see
 * the pitfalls section in README.md).
 *
 * Dev server: {@code ./gradlew :game:html:superDev} then open
 * http://localhost:8080. Static build: {@code ./gradlew :game:html:dist}.
 */
public class HtmlLauncher extends GwtApplication {
	@Override
	public GwtApplicationConfiguration getConfig () {
		GwtApplicationConfiguration config = new GwtApplicationConfiguration();
		config.padVertical = 150;
		return config;
	}

	@Override
	public ApplicationListener createApplicationListener () {
		return new Main();
	}
}