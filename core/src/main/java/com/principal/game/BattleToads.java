package com.principal.game;

import java.util.ArrayList;
import java.util.List;
import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.principal.game.entidades.Entidade;
import com.principal.game.entidades.GerenciadorInimigos;
import com.principal.game.entidades.Jogador;
import com.principal.game.visual.Hud;
import com.principal.game.visual.MenuPrincipal;
import com.principal.game.visual.TelaGameOver;
import com.principal.game.visual.TelaVitoria;
import com.principal.game.entidades.VerificadorColisao;

public class BattleToads extends ApplicationAdapter {
    private SpriteBatch batch;
    private Texture mapa;
    private Jogador jogador;
    private GerenciadorInimigos gerenciadorInimigos;
    private Hud hud;
    private MenuPrincipal menu;
    private TelaGameOver telaover;
    private TelaVitoria telavitoria;
    private boolean naTelaDeMenu = true;
    private boolean naTelaGameOver = false;
    private boolean naTelaVitoria = false;
    private VerificadorColisao Gerenciador;
    private List<Entidade> Entidades;
    private OrthographicCamera camera;

    private static final float LARGURA_MAPA = 3000f;
    private static final float ALTURA_MAPA = 720f;

    @Override
    public void create() {
        batch = new SpriteBatch();
        Entidades = new ArrayList<>();
        Gerenciador = new VerificadorColisao();
        mapa = new Texture("mapas/mapa.jpg");

        jogador = new Jogador(0, 96, 50, 80);
        hud = new Hud(jogador);
        menu = new MenuPrincipal();
        telaover = new TelaGameOver();
        telavitoria = new TelaVitoria();

        gerenciadorInimigos = new GerenciadorInimigos(jogador);
        gerenciadorInimigos.spawnFase(1);

        camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 480);
        camera.zoom = 0.5f;

        reiniciarJogo();
    }

    @Override
    public void render() {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);

        if (naTelaDeMenu) {
            batch.begin();
            menu.desenhar(batch);
            batch.end();

            if (menu.deveIniciarJogo()) {
                naTelaDeMenu = false;
            }
        } else if (jogador.jogadorMorreu()) {
            batch.begin();
            telaover.desenhar(batch);
            batch.end();

            if (telaover.deveReiniciar()) {
                reiniciarJogo();
                naTelaGameOver = false;
                naTelaDeMenu = true;
            }

        } else if (naTelaVitoria) {
            batch.begin();
            telavitoria.desenhar(batch);
            batch.end();

            if (telavitoria.deveVoltarAoMenu()) {
                reiniciarJogo();
                naTelaVitoria = false;
                naTelaDeMenu = true;
            }

        } else {
            if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.K)) {
                naTelaGameOver = true;
            }

            if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.V)) {
                naTelaVitoria = true;
            }

            if (!jogador.jogadorMorreu()) {
                jogador.atualizar(Gdx.graphics.getDeltaTime());
                gerenciadorInimigos.atualizar(Gdx.graphics.getDeltaTime());
                gerenciadorInimigos.removerMortos();
            }

            camera.zoom = 1f;

            float larguraVisivel = camera.viewportWidth * camera.zoom;
            float metadeLarguraVisivel = larguraVisivel / 2f;

            float alvoX = jogador.getPosicaoX() + jogador.getLargura() / 2;
            float novaPosX = Math.max(alvoX, metadeLarguraVisivel);

            novaPosX = Math.min(novaPosX, LARGURA_MAPA - metadeLarguraVisivel);

            camera.position.set(novaPosX, 240, 0);
            camera.update();

            batch.setProjectionMatrix(camera.combined);

            batch.begin();
            batch.draw(mapa, 0, 0, LARGURA_MAPA, ALTURA_MAPA);

            jogador.desenhar(batch);
            gerenciadorInimigos.desenhar(batch);
            hud.desenhar(batch);

            batch.end();

            gerenciadorInimigos.montarListaParaColisao(Entidades);
            Gerenciador.verificarColisoesEntreTodos(Entidades);
        }
    }

    public void reiniciarJogo() {
        jogador = new Jogador(0, 96, 50, 80);
        gerenciadorInimigos.trocarJogador(jogador);
        gerenciadorInimigos.spawnFase(1);
        hud = new Hud(jogador);

        camera.zoom = 0.5f;
        camera.position.set(400, 240, 0);
        camera.update();
    }

    @Override
    public void dispose() {
        batch.dispose();
        mapa.dispose();
        hud.dispose();
        menu.dispose();
        telaover.dispose();
        telavitoria.dispose();
    }
}