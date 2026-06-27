package com.principal.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.principal.game.entidades.EstadoEntidade;
import com.principal.game.entidades.Jogador;
import com.principal.game.entidades.Ratao;
import com.principal.game.visual.Hud;
import com.principal.game.visual.MenuPrincipal;
import com.principal.game.visual.TelaGameOver;

public class BattleToads extends ApplicationAdapter {
    private SpriteBatch batch;
    private Texture mapa;
    private Jogador jogador;
    private Ratao inimigo;
    private boolean jogadorMorreu;
    private Hud hud;
    private MenuPrincipal menu;
    private TelaGameOver telaover;
    private boolean naTelaDeMenu = true;
    private boolean naTelaGameOver = false;

    private OrthographicCamera camera;

    private static final float LARGURA_MAPA = 3000f;
    private static final float ALTURA_MAPA = 720f;

    @Override
    public void create() {
        batch = new SpriteBatch();

        mapa = new Texture("mapa.jpg");

        jogador = new Jogador(0, 96, 50, 80);

        hud = new Hud(jogador);
        menu = new MenuPrincipal();
        telaover = new TelaGameOver();

        inimigo = new Ratao(200, 96, 0, 0, null);
        inimigo.definirAlvo(jogador);

        camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 480);
        camera.zoom = 0.5f;
    }

    @Override
    public void render() {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);

        // verifica se a tela de menu e true, no momento q clicam no teclado ela deixa
        // de ser true e entra no else, assim iniciando o jogo
        if (naTelaDeMenu == true) {
            batch.begin();
            menu.desenhar(batch);
            batch.end();

            if (menu.deveIniciarJogo()) {
                naTelaDeMenu = false;
            }
        } else if (naTelaGameOver == true) {

            batch.begin();
            telaover.desenhar(batch);
            batch.end();

            if (telaover.deveReiniciar()) {
                jogador = new Jogador(0, 96, 50, 80);
                naTelaGameOver = false;
                naTelaDeMenu = true;
            }

        } else {

            //usando o k para testar a tela de over
            if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.K)) {
                naTelaGameOver = true;
            }

            if (!jogador.jogadorMorreu()) {
                jogador.atualizar(Gdx.graphics.getDeltaTime());
                inimigo.atualizar(Gdx.graphics.getDeltaTime());
            }

            camera.zoom = 1f;

            float larguraVisivel = camera.viewportWidth * camera.zoom; // ve quantos pixels do mundo a câmera está
                                                                       // mostrando na horizontal, considerando o zoom
            float metadeLarguraVisivel = larguraVisivel / 2f;

            float alvoX = jogador.getPosicaoX() + jogador.getLargura() / 2;
            float novaPosX = Math.max(alvoX, metadeLarguraVisivel);

            novaPosX = Math.min(novaPosX, LARGURA_MAPA - metadeLarguraVisivel); // impede a câmera de passar da borda
                                                                                // direita do mapa

            camera.position.set(novaPosX, 240, 0);

            camera.update(); // recalcula a matriz da câmera com a nova zoom definidos acima

            batch.setProjectionMatrix(camera.combined);

            batch.begin();
            batch.draw(mapa, 0, 0, LARGURA_MAPA, ALTURA_MAPA);

            jogador.desenhar(batch);
            inimigo.desenhar(batch);
            hud.desenhar(batch);

            batch.end();
        }

    }

    @Override
    public void dispose() {
        batch.dispose();
        mapa.dispose();
        hud.dipose();
        menu.dispose();
        telaover.dispose();
    }
}