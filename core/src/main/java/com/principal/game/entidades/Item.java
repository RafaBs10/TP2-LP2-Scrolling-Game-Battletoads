package com.principal.game.entidades;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class Item extends Entidade {
    private int tipo;
    private EstadoEntidade estado;

    public static final int TIPO_PONTOS = 1;
    public static final int TIPO_KATANA = 2;
    public static final int TIPO_VIDA = 3;

    public Item(float posicaoX, float posicaoY, float altura, float largura, TextureRegion textura, int tipo) {
        super(posicaoX, posicaoY, altura, largura, textura);
        this.tipo = tipo;
        this.estado = EstadoEntidade.NEUTRO;
        carregarSprite();
    }

    private void carregarSprite() {
        if (this.tipo == TIPO_PONTOS) {
            setTextura(new TextureRegion(new Texture("item/moeda.png")));
        } else if (this.tipo == TIPO_KATANA) {
            setTextura(new TextureRegion(new Texture("item/katana.png")));
        } else if (this.tipo == TIPO_VIDA) {
            setTextura(new TextureRegion(new Texture("item/coração.png")));
        }
    }

    @Override
    public void atualizar(float deltaTime) {
    }

    @Override
    public void desenhar(SpriteBatch batch) {
        if (getTextura() != null) {
            batch.draw(getTextura(), getPosicaoX(), getPosicaoY(), getLargura(), getAltura());
        }
    }

    @Override
    public void aoColidir(Entidade outraEntidade) {
        if (outraEntidade instanceof Jogador) {
            Jogador jogador = (Jogador) outraEntidade;
            if (this.tipo == TIPO_PONTOS) {
                jogador.adicionarPontos(100);
            } else if (this.tipo == TIPO_KATANA) {
                jogador.ativarKatana();
            } else if (this.tipo == TIPO_VIDA) {
                jogador.restaurarVida(20);
            }
            this.estado = EstadoEntidade.MORTO;
        }
    }

    public EstadoEntidade getEstado() {
        return estado;
    }

    public void setEstado(EstadoEntidade estado) {
        this.estado = estado;
    }
}