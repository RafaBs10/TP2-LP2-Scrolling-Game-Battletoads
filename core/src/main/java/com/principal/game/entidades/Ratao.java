package com.principal.game.entidades;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class Ratao extends Inimigo {

    private float velocidadeX;
    private float velocidadePerseguicao;
    private Entidade alvo;
    private static final float RAIO_PERCEPCAO = 150f; // Se tiver mt roubado com a IA achando inimigo rapido, muda esse
                                                      // valo ai

    public void definirAlvo(Entidade alvo) {
        this.alvo = alvo;
    }

    public Ratao(float posicaoX, float posicaoY, float altura, float largura, TextureRegion textura) {
        super(posicaoX, posicaoY, altura, largura, textura, 3, 50);
        setEstado(EstadoEntidade.PATRULHANDOMAPA);
        this.velocidadeX = 100f; // Velocidade base de patrulha
        this.velocidadePerseguicao = 200f; // Velocidade fixa dobrada para perseguição
    }

    @Override
    public void atualizar(float deltaTime) { // qual estado do toad
        switch (getEstado()) {
            case PATRULHANDOMAPA:
                float novaPosicaoX = getPosicaoX() + (this.velocidadeX * deltaTime);
                setPosicaoX(novaPosicaoX);
                // mathabs é pra ignorar o valor do resultado da operação, porque se for
                // negativo o resultado nao vai entrar na condição
                if (alvo != null && Math.abs(getPosicaoX() - alvo.getPosicaoX()) <= RAIO_PERCEPCAO) {
                    this.setEstado(EstadoEntidade.PERSEGUINDOJOGADOR);
                }
                break;

            case PERSEGUINDOJOGADOR:
                if (alvo != null) {
                    float diferenca = alvo.getPosicaoX() - getPosicaoX();
                    if (Math.abs(diferenca) < velocidadePerseguicao * deltaTime) {
                        setPosicaoX(alvo.getPosicaoX());
                    } else {
                        // pesquisei e uma maneira para descobrir se é para andar para direita ou
                        // esquerda é utilizando o signum, que faz com q retorne +1 se for positivo e -1
                        // se for negativo.
                        float direcao = Math.signum(diferenca);
                        float novissimaPosicaoX = getPosicaoX() + (direcao * velocidadePerseguicao * deltaTime);
                        setPosicaoX(novissimaPosicaoX);
                    }
                }
                break;

            default:
                break;
        }
    }

    @Override
    public void desenhar(SpriteBatch batch) {
        batch.draw(getTextura(), getPosicaoX(), getPosicaoY(), getLargura(), getAltura());
    }

    @Override
    public void aoColidir(Entidade outraEntidade) {
        if (outraEntidade instanceof Jogador) {
            Jogador jogadorAtingido = (Jogador) outraEntidade;
            jogadorAtingido.levarDano(1);
        }
    }
}