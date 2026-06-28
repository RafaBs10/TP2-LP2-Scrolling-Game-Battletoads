package com.principal.game.fases;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.principal.game.entidades.Jogador;
import com.principal.game.visual.TelaVitoria;


//fase dois, nao muda tanto da faseum, so muda o jeito q vai terminar, que o rafael borges vai implementar
public class FaseDois extends Fase {

    private TiledMap mapa;
    private OrthogonalTiledMapRenderer mapaRenderer;
    private static final float ESCALA_MAPA = 3000f / (70 * 64f);

    private Jogador jogador;

    private boolean mostrandoVitoria = false;
    private boolean voltarAoMenu = false;

    private TelaVitoria telaVitoria;

    public FaseDois(Jogador jogador) {
        super(2, "Fase 2");
        this.jogador = jogador;

        mapa = new TmxMapLoader().load("fase2_battletoads.tmx");
        mapaRenderer = new OrthogonalTiledMapRenderer(mapa, ESCALA_MAPA);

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

        // TODO: rafael borges por favor mexer aqui quando o boss morrer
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
        if (!mostrandoVitoria){
                    mapaRenderer.setView(projecao, 0, 0, 70 * 64 * ESCALA_MAPA, 15 * 64 * ESCALA_MAPA);
        mapaRenderer.render();
        }


    }

    public boolean isMostrandoVitoria() { 
        return mostrandoVitoria; 
    }
    public boolean deveVoltarAoMenu()   {
         return voltarAoMenu; 
        }


    //metodo de tirar as parada
    @Override
    public void dispose() {
        mapa.dispose();
        mapaRenderer.dispose();
        telaVitoria.dispose();
    }
}