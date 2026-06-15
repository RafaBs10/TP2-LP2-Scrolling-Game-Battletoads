package com.principal.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;

public class BattleToads extends ApplicationAdapter {
    private SpriteBatch batch;
    private Texture mapa;

    private OrthographicCamera camera;

    @Override
    public void create() {
        batch = new SpriteBatch();

        mapa = new Texture("mapa.png");

        camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 480);
    }

    @Override
    public void render() {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);

        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();

        batch.draw(mapa, 0, 0, 800, 480);

        batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
        mapa.dispose();
    }
}