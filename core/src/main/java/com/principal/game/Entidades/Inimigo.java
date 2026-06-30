package com.principal.game.entidades;

import com.badlogic.gdx.graphics.g2d.TextureRegion;

public abstract class Inimigo extends EntidadeAnimada {
    private int vida;
    private int pontosPorDerrota;
    private float limiteEsquerda;
    private float limiteDireita;
    private float velocidadeVertical = 0f;
    private static final float GRAVIDADE = 500f;

    public Inimigo(float posicaoX, float posicaoY, float altura, float largura, TextureRegion textura, int vida,
            int pontosPorDerrota, GerenciadorAudio audio) {
        super(posicaoX, posicaoY, altura, largura, textura);
        this.vida = vida;
        this.pontosPorDerrota = pontosPorDerrota;
        this.limiteEsquerda = posicaoX - 200f;
        this.limiteDireita = posicaoX + 200f;
        setAudios(audio);

    }

    public float getLimiteEsquerda() {
        return limiteEsquerda;
    }

    public float getLimiteDireita() {
        return limiteDireita;
    }

    public void levarDano(int quantidade) {
        vida = vida - quantidade;
        if (vida <= 0) {
            vida = 0;
            this.setEstado(EstadoEntidade.MORTO);
        } else {
            this.setEstado(EstadoEntidade.LEVANDO_DANO);
        }
    }

    public int getVida() {
        return vida;
    }

    public int getPontosPorDerrota() {
        return pontosPorDerrota;
    }

    public void aplicarGravidade(float deltaTime) {
        velocidadeVertical -= GRAVIDADE * deltaTime;
        setPosicaoY(getPosicaoY() + velocidadeVertical * deltaTime);
    }

    @Override
    public void aoTocarChao() {
        velocidadeVertical = 0;
    }

    @Override
    public void aoBaterNoTeto() {
        if (velocidadeVertical > 0) {
            velocidadeVertical = 0;
        }
    }
}