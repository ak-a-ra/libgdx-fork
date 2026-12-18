package com.template.game;

import org.robovm.apple.foundation.NSAutoreleasePool;
import org.robovm.apple.uikit.UIApplication;

import com.badlogic.gdx.backends.iosrobovm.IOSApplication;
import com.badlogic.gdx.backends.iosrobovm.IOSApplicationConfiguration;

/**
 * iOS entry point. Requires macOS + Xcode; run with:
 * {@code ./gradlew :game:ios:launchIPhoneSimulator} (or launchIOSDevice /
 * createIPA). The Info.plist placeholders (${app.name}, ${app.id}, ...) are
 * substituted by the RoboVM Gradle plugin.
 */
public class IOSLauncher extends IOSApplication.Delegate {
	@Override
	protected IOSApplication createApplication () {
		IOSApplicationConfiguration config = new IOSApplicationConfiguration();
		return new IOSApplication(new Main(), config);
	}

	public static void main (String[] argv) {
		NSAutoreleasePool pool = new NSAutoreleasePool();
		UIApplication.main(argv, null, IOSLauncher.class);
		pool.drain();
	}
}