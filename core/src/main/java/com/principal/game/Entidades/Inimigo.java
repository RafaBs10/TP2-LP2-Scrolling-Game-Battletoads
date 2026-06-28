package com.principal.game.entidades;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public abstract class Inimigo extends EntidadeAnimada {
    private int vida;
    private int pontosPorDerrota;

    public Inimigo(float posicaoX, float posicaoY, float altura, float largura, TextureRegion textura, int vida,
            int pontosPorDerrota) {
        super(posicaoX, posicaoY, altura, largura, new TextureRegion(new Texture("Hedgear_NewIdle_01_x02.png")));
        this.vida = vida;
        this.pontosPorDerrota = pontosPorDerrota;
    }

    public void levarDano(int quantidade) {
        vida = vida - quantidade;
        if (vida <= 0) {
            vida = 0;
            this.setEstado(EstadoEntidade.MORTO);
        }
    }

    public int getVida() {
        return vida;
    }

    // comendo uma pipoquinha com ropa de dormir assintindo a novela a novela
    public int getPontosPorDerrota() {
        return pontosPorDerrota;
    }
}
