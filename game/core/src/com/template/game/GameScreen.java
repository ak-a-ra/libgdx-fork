package com.template.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ScreenUtils;

/**
 * Minimal demo screen proving the template runs on every target. It needs no
 * external assets: the font is the one bundled with libGDX, everything else is
 * drawn with ShapeRenderer. Replace it with your own screens - see
 * AGENTS.md/README.md for the asset workflow ({@code game/core/assets}).
 */
public class GameScreen implements Screen {
	private static final Color SQUARE_COLOR = new Color(0.35f, 0.75f, 0.95f, 1f);
	private static final Color BACKGROUND = new Color(0.09f, 0.11f, 0.16f, 1f);

	private final ShapeRenderer shapes = new ShapeRenderer();
	private final SpriteBatch batch = new SpriteBatch();
	private final BitmapFont font = new BitmapFont();

	private float elapsed;

	@Override
	public void show () {
		elapsed = 0f;
	}

	@Override
	public void render (float delta) {
		elapsed += delta;
		ScreenUtils.clear(BACKGROUND);

		float width = Gdx.graphics.getWidth();
		float height = Gdx.graphics.getHeight();

		// A square bouncing on sine/cosine paths - pure time-driven motion,
		// no physics engine or assets involved.
		float size = Math.min(width, height) * 0.15f;
		float x = width / 2 + (float)Math.sin(elapsed * 1.3f) * (width * 0.3f) - size / 2;
		float y = height / 2 + (float)Math.cos(elapsed * 2.1f) * (height * 0.25f) - size / 2;

		shapes.begin(ShapeRenderer.ShapeType.Filled);
		shapes.setColor(SQUARE_COLOR);
		shapes.rect(x, y, size, size);
		shapes.end();

		batch.begin();
		font.setColor(Color.WHITE);
		font.draw(batch, "libGDX game template is running!", 16, height - 16);
		font.draw(batch, "Start editing game/core/src/com/template/game/GameScreen.java", 16, height - 40);
		batch.end();
	}

	@Override
	public void resize (int width, int height) {
	}

	@Override
	public void pause () {
	}

	@Override
	public void resume () {
	}

	@Override
	public void hide () {
	}

	@Override
	public void dispose () {
		shapes.dispose();
		batch.dispose();
		font.dispose();
	}
}