package com.principal.game.Entidades;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.Input.Keys;

public class Jogador extends Entidade {

    private int vidaJogador;
    private int pontos; // quando atacar e matar o inimigo vai receber pontos
    private boolean estaNoChao; // deve ser possivel fazer o jogador pular, porem n sei ainda como farei para
                                // testar
    // se esta no chao ou nao, mas coloquei a variavel aqui porque irei usar no
    // futuro.

    private boolean estaAtacando;
    private boolean estaLevandoDano;

    @Override
    public void atualizarTela() {

        PegarInput();

        if (posicaoX < 0) {
            posicaoX = 0;
        }

        if (posivaoy + getLargura() > 800) {
            posivaoy = 400 - getAltura();
        }
    }

    @Override
    public void desenharNaTela(SpriteBatch sprite) {
        sprite.draw(textura,posicaoX,posivaoy,getLargura(),getAltura());
    }

    public void PegarInput() {
        if (Gdx.input.isKeyPressed(Keys.A)) {
            posicaoX -= 4;
        } else if (Gdx.input.isKeyPressed(Keys.D)) {
            posicaoX += 4;
        } else if (Gdx.input.isKeyPressed(Keys.W)) {
            posivaoy += 4;
        } else if (Gdx.input.isKeyPressed(Keys.S)) {
            posivaoy -= 4;
        } else {
        }

        atthitbox();

    }

    public Jogador(float posicaoX, float posivaoy) {
        super(posicaoX, posivaoy, 40, 20, new TextureRegion(new Texture("ToadNeutro.png")));
        this.vidaJogador = 100;
        this.pontos = 0;
        this.estaNoChao = true;

    }

}
