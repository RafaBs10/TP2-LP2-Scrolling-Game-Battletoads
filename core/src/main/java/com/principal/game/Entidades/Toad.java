package com.principal.game.entidades;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class Toad extends Inimigo {

    private float velocidadeX;
    private float velocidadePerseguicao;
    private Entidade alvo;
    private static final float RAIO_PERCEPCAO = 150f; // Se tiver mt roubado com a IA achando inimigo rapido, muda esse
                                                      // valo ai

    public void definirAlvo(Entidade alvo) {
        this.alvo = alvo;
    }

    public Toad(float posicaoX, float posicaoY, float altura, float largura, TextureRegion textura) {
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
                float posicaoPerseguicao = getPosicaoX() + (this.velocidadePerseguicao * deltaTime);
                setPosicaoX(posicaoPerseguicao);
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
        if (outraEntidade instanceof Parede) {
            this.velocidadeX = this.velocidadeX * -1;
            this.velocidadePerseguicao = this.velocidadePerseguicao * -1; // Inverte o sentido da perseguição também
        }

        if (outraEntidade instanceof Jogador) {
            Jogador jogadorAtingido = (Jogador) outraEntidade;
            jogadorAtingido.levarDano(1);
        }
    }
}