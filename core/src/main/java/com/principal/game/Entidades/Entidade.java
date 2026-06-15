package com.principal.game.Entidades;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public abstract class Entidade {
    private float posicaoX;
    private float posivaoy;
    private SpriteBatch sprite;
    private int vida;


    public float getPosicaoX() {
        return posicaoX;
    }
    public void setPosicaoX(float posicaoX) {
        this.posicaoX = posicaoX;
    }
    public float getPosivaoy() {
        return posivaoy;
    }
    public void setPosivaoy(float posivaoy) {
        this.posivaoy = posivaoy;
    }
    public SpriteBatch getSprite() {
        return sprite;
    }
    public void setSprite(SpriteBatch sprite) {
        this.sprite = sprite;
    }
    public Entidade(float posicaoX, float posivaoy, SpriteBatch sprite) {
        this.posicaoX = posicaoX;
        this.posivaoy = posivaoy;
        this.sprite = sprite;
    }

    public void moverX(){
        posicaoX+=10;
    }

        public void movery(){
        posicaoX+=10;
    }


}
