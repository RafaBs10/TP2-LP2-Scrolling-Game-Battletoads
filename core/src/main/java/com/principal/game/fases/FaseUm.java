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
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.principal.game.entidades.Jogador;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.math.Rectangle;

public class FaseUm extends Fase {

    private TiledMap mapa;
    private TiledMapTileLayer camadaTiles;
    private OrthogonalTiledMapRenderer mapaRenderer;

    private static final float LARGURA_MAPA = 70 * 64f;
    private static final float ALTURA_MAPA = 15 * 64f;

    private Jogador jogador;

    private boolean mostrandoTransicao = false;
    private boolean irParaFaseDois = false;
    private boolean voltarAoMenu = false;

    private ShapeRenderer shapeRenderer;
    private BitmapFont fonte;
    private GlyphLayout layout;

    private OrthographicCamera cameraTela;

    public FaseUm(Jogador jogador) {
        super(1, "Fase 1");
        this.jogador = jogador;

        mapa = new TmxMapLoader().load("fase1_battletoads.tmx");
        camadaTiles = (TiledMapTileLayer) mapa.getLayers().get("Tiles");
        mapaRenderer = new OrthogonalTiledMapRenderer(mapa);

        shapeRenderer = new ShapeRenderer();
        fonte = new BitmapFont();
        fonte.getData().setScale(2f);
        layout = new GlyphLayout();

        cameraTela = new OrthographicCamera();
        cameraTela.setToOrtho(false, 800, 480);
    }

    @Override
    public void atualizar(float deltaTime) {
        // verifica a transicao, se o cara aperta enter vai pra proxima se nao ele volta
        // pro menu
        if (mostrandoTransicao) {
            if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
                irParaFaseDois = true;
            }
            if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
                voltarAoMenu = true;
            }
            return;
        }

        if (jogador.getPosicaoX() > LARGURA_MAPA - 180) {
            mostrandoTransicao = true;
        }
    }

    public float getPlayerSpawnX() {
    MapObject objetoSpawn = mapa.getLayers().get("Objetos").getObjects().get("player_spawn");

    if (objetoSpawn instanceof RectangleMapObject) {
        Rectangle retanguloSpawn = ((RectangleMapObject) objetoSpawn).getRectangle();
        return retanguloSpawn.x;
    }

    return 0;
}

public float getPlayerSpawnY() {
    MapObject objetoSpawn = mapa.getLayers().get("Objetos").getObjects().get("player_spawn");

    if (objetoSpawn instanceof RectangleMapObject) {
        Rectangle retanguloSpawn = ((RectangleMapObject) objetoSpawn).getRectangle();
        return retanguloSpawn.y;
    }

    return 128;
}

    @Override
    public void desenhar(SpriteBatch batch) {
        if (mostrandoTransicao) {

            // pausa o desenho do jogo normal
            batch.end();

            shapeRenderer.setProjectionMatrix(cameraTela.combined);
            shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
            shapeRenderer.setColor(Color.BLACK);
            shapeRenderer.rect(0, 0, 800, 480);
            shapeRenderer.end();

            batch.setProjectionMatrix(cameraTela.combined);
            batch.begin();

            fonte.setColor(Color.WHITE);
            layout.setText(fonte, "FASE 1 CONCLUIDA!");
            fonte.draw(batch, "FASE 1 CONCLUIDA!", (800 - layout.width) / 2f, 320);

            fonte.setColor(Color.GREEN);
            layout.setText(fonte, "ENTER - Proxima fase");
            fonte.draw(batch, "ENTER - Proxima fase", (800 - layout.width) / 2f, 240);

            fonte.setColor(Color.RED);
            layout.setText(fonte, "ESC - Voltar ao menu");
            fonte.draw(batch, "ESC - Voltar ao menu", (800 - layout.width) / 2f, 180);
        }
    }

    public void renderizarMapa(com.badlogic.gdx.math.Matrix4 projecao) {
        if (!mostrandoTransicao) {
            mapaRenderer.setView(projecao, 0, 0, 70 * 64 * ESCALA_MAPA, 15 * 64 * ESCALA_MAPA);
            mapaRenderer.render();
        }
    }

    public TiledMapTileLayer getCamadaTiles() {
        return camadaTiles;
    }

    public boolean isMostrandoTransicao() {
        return mostrandoTransicao;
    }

    public boolean deveIrParaFaseDois() {
        return irParaFaseDois;
    }

    public boolean deveVoltarAoMenu() {
        return voltarAoMenu;
    }

    @Override
    public void dispose() {
        mapa.dispose();
        mapaRenderer.dispose();
        shapeRenderer.dispose();
        fonte.dispose();
    }
}
