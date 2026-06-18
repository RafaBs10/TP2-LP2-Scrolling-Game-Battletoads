package com.principal.game.entidades;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
//import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.Input.Keys;

public class Jogador extends Entidade {

    private int vidaJogador;
    private int pontos; // quando atacar e matar o inimigo vai receber pontos
    private boolean estaNoChao; // deve ser possivel fazer o jogador pular, porem n sei ainda como farei para
                                // testar
    // se esta no chao ou nao, mas coloquei a variavel aqui porque irei usar no
    // futuro.

    private float alturaPulo;
    private float velocidadeVertical;
    private static final float VELOCIDADEANDANDO = 30f;
    private static final float VELOCIDADEENQUANTODESCE = 200f;

    @Override
    public void atualizar(float deltaTime) {

        pegarInput(deltaTime);
        atualizarPulo(deltaTime);

        if (getPosicaoX() < 0) {
            setPosicaoX(0);
        }
    }

    @Override
    public void desenhar(SpriteBatch batch) {
        batch.draw(getTextura(), getPosicaoX(), getPosicaoY() + alturaPulo, getLargura(), getAltura());
    }

    @Override
    public void aoColidir(Entidade outra) {
        // sera implementado quando levarDano estiver integrado com Inimigo
    }

    public void pegarInput(float deltaTime) {
        if (Gdx.input.isKeyPressed(Keys.A)) {
            setPosicaoX(getPosicaoX() - VELOCIDADEANDANDO * deltaTime);
            setEstado(EstadoEntidade.ANDANDO);
        }
        if (Gdx.input.isKeyPressed(Keys.D)) {
            setPosicaoX(getPosicaoX() + VELOCIDADEANDANDO * deltaTime);
            setEstado(EstadoEntidade.ANDANDO);
        }
        if (Gdx.input.isKeyPressed(Keys.W)) {
            setPosicaoY(getPosicaoY() + VELOCIDADEANDANDO * deltaTime);
            setEstado(EstadoEntidade.ANDANDO);
        }
        if (Gdx.input.isKeyPressed(Keys.S)) {
            setPosicaoY(getPosicaoY() - VELOCIDADEANDANDO * deltaTime);
            setEstado(EstadoEntidade.ANDANDO);
        }
        if (Gdx.input.isKeyJustPressed(Keys.SPACE)) {
            pular();

        }
    }

    public void pular() {
        if (estaNoChao == true) {
            alturaPulo = 0;
            velocidadeVertical = 140f;
            estaNoChao = false;
            setEstado(EstadoEntidade.PULANDO);
        }
    }

    @Override
    public void atualizarHitbox() {

        getHitbox().set(getPosicaoX(), getPosicaoY() + alturaPulo, getLargura(), getAltura());
    }

    public void atualizarPulo(float deltaTime) {

        // codigo gerado por Ia:
        // https://chatgpt.com/share/6a333947-c308-83e9-bf2a-1c06c1ee3dc1
        // logica de como fazer a movimentação pelo o eixo y quando pula, para dar a
        // sensacao de profundidade
        if (!estaNoChao) {

            alturaPulo += velocidadeVertical * deltaTime; // a cada frame vai aumentando o eixo y do pulo

            velocidadeVertical -= VELOCIDADEENQUANTODESCE * deltaTime; // isso vai diminuindo comforme o frame passa,
                                                                       // assim quando
                                                                       // o personagem chegar no pico do pulo, esse
                                                                       // valor vai ficar negativo,
                                                                       // assim subtraindo a altura do pulo e fazendo o
                                                                       // personagem descer.

            if (alturaPulo <= 0) {
                alturaPulo = 0;
                velocidadeVertical = 0; // aqui encostou no chao
                estaNoChao = true;
                setEstado(EstadoEntidade.NEUTRO);
            }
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