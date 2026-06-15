package com.principal.game.Entidades;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;

public abstract class Entidade {
    protected float posicaoX;
    protected float posivaoy;

    private float altura;
    private float largura;
    private Rectangle hitbox;


    protected TextureRegion textura;
    public Entidade(float posicaoX, float posivaoy, float altura, float largura, TextureRegion textura) {
        this.posicaoX = posicaoX;
        this.posivaoy = posivaoy;
        this.altura = altura;
        this.largura = largura;
        this.textura = textura;

        hitbox = new Rectangle(posicaoX, posivaoy, largura, altura);
    }
    public float getAltura() {
        return altura;
    }
    public void setAltura(float altura) {
        this.altura = altura;
    }
    public float getLargura() {
        return largura;
    }
    public void setLargura(float largura) {
        this.largura = largura;
    }
    public TextureRegion getTextura() {
        return textura;
    }
    public void setTextura(TextureRegion textura) {
        this.textura = textura;
    }

    public void atthitbox(){
        hitbox.setPosition(posicaoX,posivaoy);
    }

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



    

    
    public abstract void atualizarTela(); //e eo que vai pegar os inputs do usuario e de acordo com isso vai mudar o estado do persoangem

    public  abstract void desenharNaTela(SpriteBatch sprite);   //vai desenhar na tela de acordo com o estado do jogo
    public Rectangle getHitbox() {
        return hitbox;
    }
    public void setHitbox(Rectangle hitbox) {
        this.hitbox = hitbox;
    }


}
