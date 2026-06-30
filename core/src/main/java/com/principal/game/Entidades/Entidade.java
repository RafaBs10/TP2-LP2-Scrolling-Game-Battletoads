package com.principal.game.entidades;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;

public abstract class Entidade {
    private float posicaoX;
    private float posicaoY;

    private float altura;
    private float largura;
    private Rectangle hitbox;
    private TextureRegion textura;
    private GerenciadorAudio audios;

    public Entidade(float posicaoX, float posicaoY, float altura, float largura, TextureRegion textura) {
        this.posicaoX = posicaoX;
        this.posicaoY = posicaoY;
        this.altura = altura;
        this.largura = largura;
        this.textura = textura;

        hitbox = new Rectangle(posicaoX, posicaoY, largura, altura);
    }

    public void aoTocarChao() {
    }

    public void aoBaterNoTeto() {
    }

    public float getAltura() {
        return altura;
    }

    public void setAltura(float altura) {
        this.altura = altura;
        atualizarHitbox();
    }

    public float getLargura() {
        return largura;
    }

    public void setLargura(float largura) {
        this.largura = largura;
        atualizarHitbox();
    }

    public TextureRegion getTextura() {
        return textura;
    }

    public void setTextura(TextureRegion textura) {
        this.textura = textura;
    }

    public void atualizarHitbox() {
        hitbox.set(posicaoX, posicaoY, largura, altura);
    }

    public float getPosicaoX() {
        return posicaoX;
    }

    public void setPosicaoX(float posicaoX) {
        this.posicaoX = posicaoX;
        atualizarHitbox();
    }

    public float getPosicaoY() {
        return posicaoY;
    }

    public void setPosicaoY(float posicaoY) {
        this.posicaoY = posicaoY;
        atualizarHitbox();
    }

    public boolean estaColidindo(Entidade outra) {
        return this.hitbox.overlaps(outra.getHitbox());
    }

    public abstract void aoColidir(Entidade outra);

    public abstract void atualizar(float deltaTime); // e eo que vai pegar os inputs do usuario e de acordo com isso vai
                                                     // mudar o estado do persoangem

    public abstract void desenhar(SpriteBatch batch); // vai desenhar na tela de acordo com o estado do jogo

    public Rectangle getHitbox() {
        return hitbox;
    }

    public GerenciadorAudio getAudios() {
        return audios;
    }

    public void setAudios(GerenciadorAudio audios) {
        this.audios = audios;
    }

    public void dispose() {
    if (textura != null && textura.getTexture() != null) {
        textura.getTexture().dispose();
        textura = null;
    }
}

}
