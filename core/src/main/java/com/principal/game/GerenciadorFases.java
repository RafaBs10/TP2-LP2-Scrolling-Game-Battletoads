package com.principal.game;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.principal.game.entidades.Jogador;
import com.principal.game.fases.FaseDois;
import com.principal.game.fases.FaseUm;


//gerencia as parada das fases
public class GerenciadorFases {

    private FaseUm faseUm;
    private FaseDois faseDois;
    private int faseAtual;
    private Jogador jogador;

    //construtor inicializando os obj
    public GerenciadorFases(Jogador jogador) {
        this.jogador = jogador;
        this.faseAtual = 1;

        faseUm = new FaseUm(jogador);
        faseDois = new FaseDois(jogador);
    }

    // atualiza para onde ir a fase
    public void atualizar(float deltaTime) {
        if (faseAtual == 1) {
            faseUm.atualizar(deltaTime);

            if (faseUm.deveIrParaFaseDois()) {
                faseAtual = 2;

                jogador.setPosicaoX(0);
                jogador.setPosicaoY(96);
            }
        } else if (faseAtual == 2) {
            faseDois.atualizar(deltaTime);
        }
    }

    //desenha a fase na tela

    public void desenhar(SpriteBatch batch) {
        if (faseAtual == 1) {
            faseUm.desenhar(batch);
        } else if (faseAtual == 2) {
            faseDois.desenhar(batch);
        }
    }


    //renderiza o mapa
    public void renderizarMapa(com.badlogic.gdx.math.Matrix4 projecao) {
        if (faseAtual == 1) {
            faseUm.renderizarMapa(projecao);
        } else if (faseAtual == 2) {
            faseDois.renderizarMapa(projecao);
        }
    }

    //verifica se volta pro menu
    public boolean deveVoltarAoMenu() {
        if (faseAtual == 1) {
            return faseUm.deveVoltarAoMenu();
        } else if (faseAtual == 2) {
            return faseDois.deveVoltarAoMenu();
        }
        return false;
    }

    //getters

    public int getFaseAtual() {
        return faseAtual;
    }

    //metodo q tira as parada do gerenciador
    public void dispose() {
        faseUm.dispose();
        faseDois.dispose();
    }
}