package com.principal.game.fases;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

//classe fase com as parada pra um e dois
public abstract class Fase {

    protected int numeroFase;
    protected String nomeFase;

    public Fase(int numeroFase, String nomeFase) {
        this.numeroFase = numeroFase;
        this.nomeFase = nomeFase;
    }

    public abstract void atualizar(float deltaTime);

    public abstract void desenhar(SpriteBatch batch);

    public abstract void dispose();

    public int getNumeroFase() {
        return numeroFase;
    }

    public String getNomeFase() {
        return nomeFase;
    }
}