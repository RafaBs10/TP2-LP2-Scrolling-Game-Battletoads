package com.principal.game;

import java.util.ArrayList;
import java.util.List;
import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.utils.ScreenUtils;
import com.principal.game.entidades.Entidade;
import com.principal.game.entidades.GerenciadorAudio;
import com.principal.game.entidades.GerenciadorInimigos;
import com.principal.game.entidades.Jogador;
import com.principal.game.entidades.VerificadorColisao;
import com.principal.game.visual.Hud;
import com.principal.game.visual.MenuPrincipal;
import com.principal.game.visual.TelaGameOver;
import com.principal.game.visual.TelaVitoria;

public class BattleToads extends ApplicationAdapter {

    private SpriteBatch batch;
    private Jogador jogador;
    private GerenciadorInimigos gerenciadorInimigos;
    private Hud hud;
    private MenuPrincipal menu;
    private TelaGameOver telaover;
    private TelaVitoria telavitoria;
    private GerenciadorFases gerenciadorFases;

    private boolean naTelaDeMenu = true;
    private boolean naTelaVitoria = false;
    private VerificadorColisao gerenciadorColisao;
    private List<Entidade> entidades;
    private GerenciadorAudio audio;

    private OrthographicCamera camera;

    private static final float LARGURA_MAPA = 70 * 64f;
    private static final float ALTURA_MAPA = 15 * 64f;

    @Override
    public void create() {
        batch = new SpriteBatch();
        entidades = new ArrayList<>();
        gerenciadorColisao = new VerificadorColisao();
        audio = new GerenciadorAudio();

        camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 480);
        camera.zoom = 0.5f;

        menu = new MenuPrincipal();
        telaover = new TelaGameOver();
        telavitoria = new TelaVitoria();

        jogador = new Jogador(0, 150, 70, 80);
        jogador.setAudios(audio);
        gerenciadorInimigos = new GerenciadorInimigos(jogador);

        reiniciarJogo();
    }

    @Override
    public void render() {
        ScreenUtils.clear(18 / 255f, 20 / 255f, 35 / 255f, 1f);
        System.out.println("Jogador Y fase 1: " + jogador.getPosicaoY());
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
            float deltaTime = Gdx.graphics.getDeltaTime();

            TiledMapTileLayer camadaTiles = gerenciadorFases.getCamadaTilesAtual();

            jogador.atualizar(deltaTime);
            gerenciadorInimigos.atualizar(deltaTime);
            gerenciadorInimigos.removerMortos();

            gerenciadorColisao.verificarColisaoComMapa(jogador, camadaTiles);
            gerenciadorInimigos.verificarColisaoComMapa(gerenciadorColisao, camadaTiles);
            gerenciadorInimigos.montarListaParaColisao(entidades);

            gerenciadorColisao.verificarColisoesEntreTodos(entidades);
            gerenciadorColisao.verificarAtaqueDoJogador(jogador, entidades);
            gerenciadorInimigos.removerMortos();

            gerenciadorFases.atualizar(deltaTime);

            if (gerenciadorFases.deveVoltarAoMenu()) {
                reiniciarJogo();
                naTelaDeMenu = true;
                return;
            }

            atualizarCamera();

            gerenciadorFases.renderizarMapa(camera.combined);

            batch.setProjectionMatrix(camera.combined);
            batch.begin();

            jogador.desenhar(batch);
            gerenciadorInimigos.desenhar(batch);
            hud.desenhar(batch);
            gerenciadorFases.desenhar(batch);

            batch.end();
        }
    }

    private void atualizarCamera() {
        camera.zoom = 1f;

        float larguraVisivel = camera.viewportWidth * camera.zoom;
        float metadeLarguraVisivel = larguraVisivel / 2f;

        float alturaVisivel = camera.viewportHeight * camera.zoom;
        float metadeAlturaVisivel = alturaVisivel / 2f;

        float alvoX = jogador.getPosicaoX() + jogador.getLargura() / 2f;
        float novaPosX = Math.max(alvoX, metadeLarguraVisivel);
        novaPosX = Math.min(novaPosX, LARGURA_MAPA - metadeLarguraVisivel);

        float alvoY = jogador.getPosicaoY() + jogador.getAltura() / 2f;
        float novaPosY = Math.max(alvoY, metadeAlturaVisivel);
        novaPosY = Math.min(novaPosY, ALTURA_MAPA - metadeAlturaVisivel);

        camera.position.set(novaPosX, novaPosY, 0);
        camera.update();
    }

    public void reiniciarJogo() {
        jogador = new Jogador(0, 150, 70, 80);
        jogador.setAudios(audio);
        gerenciadorInimigos.trocarJogador(jogador);
        gerenciadorInimigos.spawnFase(1);
        hud = new Hud(jogador);

        if (gerenciadorFases != null) {
            gerenciadorFases.dispose();
        }
        gerenciadorFases = new GerenciadorFases(jogador);

        jogador.setPosicaoX(gerenciadorFases.getPlayerSpawnXAtual());
        jogador.setPosicaoY(gerenciadorFases.getPlayerSpawnYAtual());
        jogador.aoTocarChao();

        entidades.clear();
        entidades.add(jogador);

        camera.zoom = 0.5f;
        camera.position.set(400, 240, 0);
        camera.update();
    }

    @Override
    public void dispose() {
        batch.dispose();
        hud.dispose();
        menu.dispose();
        telaover.dispose();
        telavitoria.dispose();
        gerenciadorFases.dispose();
        gerenciadorInimigos.dispose();
        audio.dispose();
    }
}