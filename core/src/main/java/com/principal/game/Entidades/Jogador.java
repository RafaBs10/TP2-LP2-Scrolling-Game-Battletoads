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
    private static final float VELOCIDADE = 30f;

    @Override
    public void atualizar(float deltaTime) {

        pegarInput(deltaTime);

        if (getPosicaoX() < 0) {
            setPosicaoX(0);
        }
    }

    @Override
    public void desenhar(SpriteBatch batch) {
        batch.draw(getTextura(), getPosicaoX(), getPosicaoY(), getLargura(), getAltura());
    }

    @Override
    public void aoColidir(Entidade outra) {
        // sera implementado quando levarDano estiver integrado com Inimigo
    }

    public void pegarInput(float deltaTime) {
        if (Gdx.input.isKeyPressed(Keys.A)) {
            setPosicaoX(getPosicaoX() - VELOCIDADE * deltaTime);
        }
        if (Gdx.input.isKeyPressed(Keys.D)) {
            setPosicaoX(getPosicaoX() + VELOCIDADE * deltaTime);
        }
        if (Gdx.input.isKeyPressed(Keys.W)) {
            setPosicaoY(getPosicaoY() + VELOCIDADE * deltaTime);
        }
        if (Gdx.input.isKeyPressed(Keys.S)) {
            setPosicaoY(getPosicaoY() - VELOCIDADE * deltaTime);
        }
    }

    public void levarDano(int dano) {
        this.vidaJogador -= dano;
    }

    public int getVida() {
        return vidaJogador;
    }

    public int getPontuacao() {
        return pontos;
    }

    public Jogador(float posicaoX, float posicaoY) {
        super(posicaoX, posicaoY, 40, 20, new TextureRegion(new Texture("ToadNeutro.png")));
        this.vidaJogador = 100;
        this.pontos = 0;
        this.estaNoChao = true;

    }
}