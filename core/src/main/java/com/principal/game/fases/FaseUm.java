package com.principal.game.fases;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.principal.game.entidades.Jogador;

public class FaseUm extends Fase {

    private TiledMap mapa;
    private OrthogonalTiledMapRenderer mapaRenderer;

    // ajusta tamanho do mapa na tela
    private static final float ESCALA_MAPA = 3000f / (70 * 64f);

    private Jogador jogador;

    // variaveis de verificacao
    private boolean mostrandoTransicao = false;
    private boolean irParaFaseDois = false;
    private boolean voltarAoMenu = false;

    private ShapeRenderer shapeRenderer;
    private BitmapFont fonte;
    private GlyphLayout layout;

    private OrthographicCamera cameraTela;

    // contrutor da fase um
    public FaseUm(Jogador jogador) {
        super(1, "Fase 1");
        // pega o jogador
        this.jogador = jogador;

        // carrega o mapa com a escala correta
        mapa = new TmxMapLoader().load("fase1_battletoads.tmx");
        mapaRenderer = new OrthogonalTiledMapRenderer(mapa, ESCALA_MAPA);

        // mede os textos e desenha fonte
        shapeRenderer = new ShapeRenderer();
        fonte = new BitmapFont();
        fonte.getData().setScale(2f);
        layout = new GlyphLayout();

        // deixa camera no tamanho da tela
        cameraTela = new OrthographicCamera();
        cameraTela.setToOrtho(false, 800, 480);
    }

    @Override
    public void atualizar(float deltaTime) {
        // verifica a transicao, se o cara aperta enter vai pra proxima se nao ele volta
        // pro menu
        if (mostrandoTransicao == false) {
            if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
                irParaFaseDois = true;
            }
            if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
                voltarAoMenu = true;
            }
            return;
        }

        // pegar o limite do mapa1
        if (jogador.getPosicaoX() > 2900) {
            mostrandoTransicao = true;
        }
    }

    @Override
    public void desenhar(SpriteBatch batch) {
        if (mostrandoTransicao == false) {

            // pausa o desenho do jogo normal
            batch.end();

            // coloca o fundo do codigo preto
            shapeRenderer.setProjectionMatrix(cameraTela.combined);
            shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
            shapeRenderer.setColor(Color.BLACK);
            shapeRenderer.rect(0, 0, 800, 480);
            shapeRenderer.end();

            // prepara pra desenhar as letrinha
            batch.setProjectionMatrix(cameraTela.combined);
            batch.begin();

            // seta o texto
            fonte.setColor(Color.WHITE);
            layout.setText(fonte, "FASE 1 CONCLUIDA!");
            fonte.draw(batch, "FASE 1 CONCLUIDA!", (800 - layout.width) / 2f, 320);

            // seta segundo texto
            fonte.setColor(Color.GREEN);
            layout.setText(fonte, "ENTER - Proxima fase");
            fonte.draw(batch, "ENTER - Proxima fase", (800 - layout.width) / 2f, 240);

            // seta terceiro texto
            fonte.setColor(Color.RED);
            layout.setText(fonte, "ESC - Voltar ao menu");
            fonte.draw(batch, "ESC - Voltar ao menu", (800 - layout.width) / 2f, 180);
        }
    }

    public void renderizarMapa(com.badlogic.gdx.math.Matrix4 projecao) {
        if (mostrandoTransicao == false) {
            mapaRenderer.setView(projecao, 0, 0, 70 * 64 * ESCALA_MAPA, 15 * 64 * ESCALA_MAPA);
            mapaRenderer.render();
        }

    }

    //metodos getters
    public boolean isMostrandoTransicao() {
        return mostrandoTransicao;
    }

    public boolean deveIrParaFaseDois() {
        return irParaFaseDois;
    }

    public boolean deveVoltarAoMenu() {
        return voltarAoMenu;
    }

    //metodo pra tirar as parada da tela
    @Override
    public void dispose() {
        mapa.dispose();
        mapaRenderer.dispose();
        shapeRenderer.dispose();
        fonte.dispose();
    }
}