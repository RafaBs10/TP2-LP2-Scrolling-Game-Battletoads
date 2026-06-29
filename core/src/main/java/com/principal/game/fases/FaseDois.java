package com.principal.game.fases;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.principal.game.entidades.Jogador;
import com.principal.game.visual.TelaVitoria;

public class FaseDois extends Fase {

    private TiledMap mapa;
    private TiledMapTileLayer camadaTiles;
    private OrthogonalTiledMapRenderer mapaRenderer;

    private static final float LARGURA_MAPA = 70 * 64f;
    private static final float ALTURA_MAPA = 15 * 64f;

    private Jogador jogador;

    private boolean mostrandoVitoria = false;
    private boolean voltarAoMenu = false;

    private TelaVitoria telaVitoria;

    public FaseDois(Jogador jogador) {
        super(2, "Fase 2");
        this.jogador = jogador;

        mapa = new TmxMapLoader().load("fase2_battletoads.tmx");
        camadaTiles = (TiledMapTileLayer) mapa.getLayers().get("Tiles");
        mapaRenderer = new OrthogonalTiledMapRenderer(mapa);

        telaVitoria = new TelaVitoria();
    }

    @Override
    public void atualizar(float deltaTime) {
        if (mostrandoVitoria == true) {
            if (telaVitoria.deveVoltarAoMenu()) {
                voltarAoMenu = true;
            }
            return;
        }

        // Coloque aqui a regra para derrotar o boss.
    }

    public void bossDerrotado() {
        mostrandoVitoria = true;
    }

    @Override
    public void desenhar(SpriteBatch batch) {
        if (mostrandoVitoria == true) {
            telaVitoria.desenhar(batch);
        }
    }

    public void renderizarMapa(com.badlogic.gdx.math.Matrix4 projecao) {
        if (!mostrandoVitoria) {
            mapaRenderer.setView(projecao, 0, 0, LARGURA_MAPA, ALTURA_MAPA);
            mapaRenderer.render();
        }
    }

    public TiledMapTileLayer getCamadaTiles() {
        return camadaTiles;
    }

    public boolean isMostrandoVitoria() {
        return mostrandoVitoria;
    }

    public boolean deveVoltarAoMenu() {
        return voltarAoMenu;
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
    public void dispose() {
        mapa.dispose();
        mapaRenderer.dispose();
        telaVitoria.dispose();
    }
}
