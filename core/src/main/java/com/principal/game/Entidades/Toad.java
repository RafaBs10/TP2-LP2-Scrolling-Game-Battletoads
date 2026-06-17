package com.principal.game.Entidades;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class Toad extends Inimigo {

    private float velocidadeX;
    private float velocidadePerseguicao;

    public Toad(float posicaoX, float posicaoY, float altura, float largura, TextureRegion textura) {
        super(posicaoX, posicaoY, altura, largura, textura, 3, 50);
        this.velocidadeX = 100f; // Velocidade base de patrulha
        this.velocidadePerseguicao = 200f; // Velocidade fixa dobrada para perseguição
    }

    @Override
    public void atualizar(float deltaTime) { // qual estado do toad
        switch (getEstado()) {
            case PATRULHANDOMAPA:
                float novaPosicaoX = getPosicaoX() + (this.velocidadeX * deltaTime);
                setPosicaoX(novaPosicaoX);

                if (getPosicaoX() < 3) {// tem q mudar esse coco depois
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
        batch.draw(getTextura(), getPosicaoX(), getPosicaoY());
    }

    @Override
    public void aoColidir(Entidade outraEntidade) {
        if (outraEntidade instanceof Parede) { // ESSE ERRO É PQ NAO EXISTE A CLASSE ESPECIFICA PARA PAREDES NEM NADA DO
                                               // TIPO ENTAO NAO É UM ERRO E SIM ALGO Q TA FALTANDO NO CODIGO
            this.velocidadeX = this.velocidadeX * -1;
            this.velocidadePerseguicao = this.velocidadePerseguicao * -1; // Inverte o sentido da perseguição também
        }

        if (outraEntidade instanceof Jogador) {
            Jogador jogadorAtingido = (Jogador) outraEntidade;
            jogadorAtingido.levarDano(1);
        }
    }
}