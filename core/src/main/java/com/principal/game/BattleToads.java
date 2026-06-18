package com.principal.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.principal.game.entidades.Jogador;
import com.principal.game.entidades.Ratao;

public class BattleToads extends ApplicationAdapter {
    private SpriteBatch batch;
    private Texture mapa;
    private Jogador jogador;
    private Ratao inimigo;

    private OrthographicCamera camera;

    @Override
    public void create() {
        batch = new SpriteBatch();

        mapa = new Texture("mapa.png");

        jogador = new Jogador(100, 100);

        inimigo = new Ratao(200, 200, 0, 0, null);
        inimigo.definirAlvo(jogador);

        camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 480);
    }

    @Override
    public void render() {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);

        jogador.atualizar(Gdx.graphics.getDeltaTime());
        inimigo.atualizar(Gdx.graphics.getDeltaTime());

        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();

        batch.draw(mapa, 0, 0, 800, 480);

        jogador.desenhar(batch);
        inimigo.desenhar(batch);

        batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
        mapa.dispose();
    }
}