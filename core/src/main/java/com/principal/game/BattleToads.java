package com.principal.game;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JList;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.principal.game.entidades.Entidade;
import com.principal.game.entidades.EstadoEntidade;
import com.principal.game.entidades.Jogador;
import com.principal.game.entidades.Ratao;
import com.principal.game.entidades.VerificadorColisao;

import com.principal.game.visual.Hud;
import com.principal.game.visual.MenuPrincipal;
import com.principal.game.visual.TelaGameOver;


//classe principal
public class BattleToads extends ApplicationAdapter {

    private SpriteBatch batch;
    private Jogador jogador;
    private Ratao inimigo;
    private Hud hud;
    private MenuPrincipal menu;
    private TelaGameOver telaover;
    private GerenciadorFases gerenciadorFases;

    private boolean naTelaDeMenu = true;
    private VerificadorColisao Gerenciador;
    private List<Entidade> Entidades;

    private OrthographicCamera camera;

    private static final float LARGURA_MAPA = 3000f;
    private static final float ALTURA_MAPA  = 720f;

    //funcao create
    @Override
    public void create() {
        batch = new SpriteBatch();
        Entidades = new ArrayList<>();
        Gerenciador = new VerificadorColisao();
        //mapa = new Texture("mapa.jpg");

        jogador = new Jogador(0, 96, 50, 80);

        inimigo = new Ratao(200, 96, 0, 0, null);
        inimigo.definirAlvo(jogador);

        camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 480);
        camera.zoom = 0.5f;

        menu    = new MenuPrincipal();
        telaover = new TelaGameOver();

        reiniciarJogo();
        Entidades.add(inimigo);
        Entidades.add(jogador);
    }

    //funcao render
    @Override
    public void render() {
        ScreenUtils.clear(18 / 255f,20 / 255f, 35 / 255f, 1f);



    Gerenciador.verificarColisoesEntreTodos(Entidades);

        //verificador de tela menu
        if (naTelaDeMenu == true) {
            batch.begin();
            menu.desenhar(batch);
            batch.end();

            if (menu.deveIniciarJogo()) {
                naTelaDeMenu = false;
            }

            //verifica se morreu
        } else if (jogador.getEstado() == EstadoEntidade.MORTO) {
            batch.begin();
            telaover.desenhar(batch);
            batch.end();
    


            if (telaover.deveReiniciar()) {
                reiniciarJogo();
                naTelaDeMenu = true;
            }

            //se nada dql aconteceu acontece o else
        } else {
            jogador.atualizar(Gdx.graphics.getDeltaTime());
            inimigo.atualizar(Gdx.graphics.getDeltaTime());

            gerenciadorFases.atualizar(Gdx.graphics.getDeltaTime());

            if (gerenciadorFases.deveVoltarAoMenu()) {
                reiniciarJogo();
                naTelaDeMenu = true;
            }

            camera.zoom = 1f;

            float larguraVisivel       = camera.viewportWidth * camera.zoom;
            float metadeLarguraVisivel = larguraVisivel / 2f;

            float alvoX    = jogador.getPosicaoX() + jogador.getLargura() / 2;
            float novaPosX = Math.max(alvoX, metadeLarguraVisivel);
            novaPosX       = Math.min(novaPosX, LARGURA_MAPA - metadeLarguraVisivel);

            camera.position.set(novaPosX, 240, 0);
            camera.update();

            //renderiza a fase
            gerenciadorFases.renderizarMapa(camera.combined);

            batch.setProjectionMatrix(camera.combined);
            batch.begin();

            //desenha as coisas do jogo
            jogador.desenhar(batch);
            inimigo.desenhar(batch);
            hud.desenhar(batch);
            gerenciadorFases.desenhar(batch);

            batch.end();
        }
    }

    //reinicia jogo, pra nao ficar reiniciando fase como se tive no meio dela
    public void reiniciarJogo() {
        jogador = new Jogador(0, 96, 50, 80);

        inimigo = new Ratao(200, 96, 0, 0, null);
        inimigo.definirAlvo(jogador);

        hud = new Hud(jogador);

        if (gerenciadorFases != null) {
            gerenciadorFases.dispose();
        }
        //coloca o jogador na fase 
        gerenciadorFases = new GerenciadorFases(jogador);

        camera.zoom = 0.5f;
        camera.position.set(400, 240, 0);
        camera.update();
    }

    //tira a galera toda
    @Override
    public void dispose() {
        batch.dispose();
        hud.dispose();
        menu.dispose();
        telaover.dispose();
        gerenciadorFases.dispose();
    }
}