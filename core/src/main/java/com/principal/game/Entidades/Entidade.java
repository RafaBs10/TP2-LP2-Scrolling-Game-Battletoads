package com.principal.game.entidades;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;

public abstract class Entidade {
    private float posicaoX;
    private float posicaoY;

    private float altura;
    private float largura;
    private Rectangle hitbox;
    private EstadoEntidade estado;
    private Animation<TextureRegion> animacaoAndando;
    private Animation<TextureRegion> animacaoPulando;
    private Animation<TextureRegion> animacaoAtacando;
    private Animation<TextureRegion> animacaolevandoDano;
    private Animation<TextureRegion> animacaomorrendo;
    public void setLevandoDano(Animation<TextureRegion> levandoDano) {
        this.animacaolevandoDano = levandoDano;
    }

    public void setMorrendo(Animation<TextureRegion> morrendo) {
        this.animacaomorrendo = morrendo;
    }

    public boolean animacaoAtacandoTerminou() {
    if (animacaoAtacando == null) {
        return true; // sem animação cadastrada, ja retorna auto
    }
    return animacaoAtacando.isAnimationFinished(tempoEstado);
}

    private float tempoEstado;
    private TextureRegion textura;

    public Entidade(float posicaoX, float posicaoY, float altura, float largura, TextureRegion textura) {
        this.posicaoX = posicaoX;
        this.posicaoY = posicaoY;
        this.altura = altura;
        this.largura = largura;
        this.textura = textura;

        this.estado = EstadoEntidade.NEUTRO;

        hitbox = new Rectangle(posicaoX, posicaoY, largura, altura);
    }

    public float getAltura() {
        return altura;
    }



    public void setAnimacaoAndando(Animation<TextureRegion> animacao) {
        this.animacaoAndando = animacao;
    }

    public void setAnimacaoPulando(Animation<TextureRegion> animacao) {
        this.animacaoPulando = animacao;
    }

    public void setAnimacaoAtacando(Animation<TextureRegion> animacao) {
        this.animacaoAtacando = animacao;
    }

    public void setAltura(float altura) {
        this.altura = altura;
        atualizarHitbox();
    }

    public boolean animacaoLevandoDanoTerminou() {
    if (animacaolevandoDano == null) {
        return true;
    }
    return animacaolevandoDano.isAnimationFinished(tempoEstado);
}


public boolean animacaoMorrendoTerminou() {
    if (animacaomorrendo == null) {
        return true;
    }
    return animacaomorrendo.isAnimationFinished(tempoEstado);
}



    public TextureRegion getFrameAtual() {
    if (estado == EstadoEntidade.ANDANDO) {
        if (animacaoAndando != null) {
            return animacaoAndando.getKeyFrame(tempoEstado, true);
        } else {
            return textura;
        }
    } else if (estado == EstadoEntidade.PULANDO) {
        if (animacaoPulando != null) {
            return animacaoPulando.getKeyFrame(tempoEstado, true);
        } else {
            return textura;
        }
    } else if (estado == EstadoEntidade.ATACANDO) {
        if (animacaoAtacando != null) {
            return animacaoAtacando.getKeyFrame(tempoEstado, true);
        } else {
            return textura;
        }
    } else if (estado == EstadoEntidade.LEVANDO_DANO) {
        if (animacaolevandoDano != null) {
            return animacaolevandoDano.getKeyFrame(tempoEstado, true);
        } else {
            return textura;
        }
    } else if (estado == EstadoEntidade.MORTO) {
        if (animacaomorrendo != null) {
            return animacaomorrendo.getKeyFrame(tempoEstado, false);
        } else {
            return textura;
        }
    } else {
        return textura;
    }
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

    public void carregarAnimacoes(){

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

      public void atualizarAnimacao(float deltaTime) {
        tempoEstado += deltaTime;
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

    public EstadoEntidade getEstado() {
        return estado;
    }

    public void setEstado(EstadoEntidade estado) {
        if (this.estado != estado) {
        this.tempoEstado = 0f;
    }
    this.estado = estado;
    }

}