package com.principal.game;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.principal.game.entidades.Jogador;
import com.principal.game.fases.FaseDois;
import com.principal.game.fases.FaseUm;

public class GerenciadorFases {

    private FaseUm faseUm;
    private FaseDois faseDois;
    private int faseAtual;
    private Jogador jogador;

    public GerenciadorFases(Jogador jogador) {
        this.jogador = jogador;
        this.faseAtual = 1;

        faseUm = new FaseUm(jogador);
        faseDois = new FaseDois(jogador);
    }

    public float getPlayerSpawnXAtual() {
        if (faseAtual == 1) {
            return faseUm.getPlayerSpawnX();
        } else {
            return faseDois.getPlayerSpawnX();
        }
    }

    public float getPlayerSpawnYAtual() {
        if (faseAtual == 1) {
            return faseUm.getPlayerSpawnY();
        } else {
            return faseDois.getPlayerSpawnY();
        }
    }

    public void atualizar(float deltaTime) {
        if (faseAtual == 1) {
            faseUm.atualizar(deltaTime);

            if (faseUm.deveIrParaFaseDois()) {
                faseAtual = 2;
                jogador.setPosicaoX(0);
                jogador.setPosicaoY(128);
            }

        if (faseUm.deveIrParaFaseDois()) {
            faseAtual = 2;

            jogador.setPosicaoX(faseDois.getPlayerSpawnX());
            jogador.setPosicaoY(faseDois.getPlayerSpawnY());

            jogador.atualizarHitbox();
            jogador.aoTocarChao();
        }

    } else if (faseAtual == 2) {
        faseDois.atualizar(deltaTime);
    }
}

    public void desenhar(SpriteBatch batch) {
        if (faseAtual == 1) {
            faseUm.desenhar(batch);
        } else if (faseAtual == 2) {
            faseDois.desenhar(batch);
        }
    }

    public void renderizarMapa(com.badlogic.gdx.math.Matrix4 projecao) {
        if (faseAtual == 1) {
            faseUm.renderizarMapa(projecao);
        } else if (faseAtual == 2) {
            faseDois.renderizarMapa(projecao);
        }
    }

    public TiledMapTileLayer getCamadaTilesAtual() {
        if (faseAtual == 1) {
            return faseUm.getCamadaTiles();
        } else {
            return faseDois.getCamadaTiles();
        }
    }

    public boolean deveVoltarAoMenu() {
        if (faseAtual == 1) {
            return faseUm.deveVoltarAoMenu();
        } else if (faseAtual == 2) {
            return faseDois.deveVoltarAoMenu();
        }
        return false;
    }

    public int getFaseAtual() {
        return faseAtual;
    }

    public void dispose() {
        faseUm.dispose();
        faseDois.dispose();
    }
}
