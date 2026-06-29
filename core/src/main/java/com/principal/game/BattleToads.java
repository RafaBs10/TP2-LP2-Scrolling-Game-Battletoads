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
import com.principal.game.entidades.EstadoEntidade;
import com.principal.game.entidades.Jogador;
import com.principal.game.entidades.VerificadorColisao;
import com.principal.game.visual.Hud;
import com.principal.game.visual.MenuPrincipal;
import com.principal.game.visual.TelaGameOver;
import com.principal.game.entidades.GerenciadorInimigos;
import com.principal.game.entidades.Jogador;
import com.principal.game.visual.Hud;
import com.principal.game.visual.MenuPrincipal;
import com.principal.game.visual.TelaGameOver;
import com.principal.game.visual.TelaVitoria;
import com.principal.game.entidades.VerificadorColisao;

public class BattleToads extends ApplicationAdapter {

    private SpriteBatch batch;
    private Jogador jogador;
    private GerenciadorInimigos gerenciadorInimigos;
    private Hud hud;
    private MenuPrincipal menu;
    private TelaGameOver telaover;
    private GerenciadorFases gerenciadorFases;

    private boolean naTelaDeMenu = true;
    private VerificadorColisao gerenciadorColisao;
    private List<Entidade> entidades;

    private boolean naTelaGameOver = false;
    private boolean naTelaVitoria = false;
    private VerificadorColisao Gerenciador;
    private List<Entidade> Entidades;
    private OrthographicCamera camera;

    private static final float LARGURA_MAPA = 70 * 64f;
    private static final float ALTURA_MAPA = 15 * 64f;

    @Override
    public void create() {
        batch = new SpriteBatch();
        entidades = new ArrayList<>();
        gerenciadorColisao
         = new VerificadorColisao();
        //mapa = new Texture("mapa.jpg");

        jogador = new Jogador(0, 96, 50, 80);
        entidades = new ArrayList<>();
        gerenciadorColisao = new VerificadorColisao();
        Entidades = new ArrayList<>();
        Gerenciador = new VerificadorColisao();
        mapa = new Texture("mapas/mapa.jpg");

        jogador = new Jogador(0, 96, 50, 80);
        hud = new Hud(jogador);
        menu = new MenuPrincipal();
        telaover = new TelaGameOver();
        telavitoria = new TelaVitoria();

        gerenciadorInimigos = new GerenciadorInimigos(jogador);

        camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 480);
        camera.zoom = 0.5f;

        menu = new MenuPrincipal();
        telaover = new TelaGameOver();

        reiniciarJogo();
    }

    @Override
    public void render() {
        ScreenUtils.clear(18 / 255f, 20 / 255f, 35 / 255f, 1f);

        if (naTelaDeMenu == true) {
            batch.begin();
            menu.desenhar(batch);
            batch.end();

            if (menu.deveIniciarJogo()) {
                naTelaDeMenu = false;
            }

        } else if (jogador.getEstado() == EstadoEntidade.MORTO) {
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
            float deltaTime = Gdx.graphics.getDeltaTime();

            jogador.atualizar(deltaTime);
            inimigo.atualizar(deltaTime);

            TiledMapTileLayer camadaTiles = gerenciadorFases.getCamadaTilesAtual();

            gerenciadorColisao.verificarColisaoComMapa(jogador, camadaTiles);
            gerenciadorColisao.verificarColisaoComMapa(inimigo, camadaTiles);
            gerenciadorColisao.verificarColisoesEntreTodos(entidades);

            gerenciadorFases.atualizar(deltaTime);

            if (gerenciadorFases.deveVoltarAoMenu()) {
                reiniciarJogo();
                naTelaDeMenu = true;
                return;
            if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.K)) {
                naTelaGameOver = true;
            }

            atualizarCamera();

            gerenciadorFases.renderizarMapa(camera.combined);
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

            jogador.desenhar(batch);
            gerenciadorInimigos.desenhar(batch);
            hud.desenhar(batch);
            gerenciadorFases.desenhar(batch);

            batch.end();

            gerenciadorInimigos.montarListaParaColisao(Entidades);
            Gerenciador.verificarColisoesEntreTodos(Entidades);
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
        
        jogador = new Jogador(0, 150, 50, 80);

        inimigo = new Ratao(200, 128, 40, 20, null);
        inimigo.definirAlvo(jogador);

        entidades.clear();
        entidades.add(jogador);
        entidades.add(inimigo);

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
    entidades.add(inimigo);

    camera.zoom = 0.5f;
    camera.position.set(400, 240, 0);
    camera.update();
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
        hud.dispose();
        menu.dispose();
        telaover.dispose();
        gerenciadorFases.dispose();
    }
}
