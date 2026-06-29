package com.principal.game.entidades;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class EntidadeAnimada extends Entidade {
    private Animation<TextureRegion> animacaoAndando;
    private Animation<TextureRegion> animacaoPulando;
    private Animation<TextureRegion> animacaoAtacando;
    private Animation<TextureRegion> animacaolevandoDano;
    private Animation<TextureRegion> animacaomorrendo;
    private Animation<TextureRegion> animacaoParado;
    private float tempoEstado;
    private EstadoEntidade estado;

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

    public void setanimacaoParado(Animation<TextureRegion> parado) {
        this.animacaoParado = parado;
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
        if (estado == EstadoEntidade.NEUTRO) {
            if (animacaoParado != null) {
                return animacaoParado.getKeyFrame(tempoEstado, true);
            } else {
                return getTextura();
            }
        } else if (estado == EstadoEntidade.ANDANDO) {
            if (animacaoAndando != null) {
                return animacaoAndando.getKeyFrame(tempoEstado, true);
            } else {
                return getTextura();
            }
        } else if (estado == EstadoEntidade.PULANDO) {
            if (animacaoPulando != null) {
                return animacaoPulando.getKeyFrame(tempoEstado, true);
            } else {
                return getTextura();
            }
        } else if (estado == EstadoEntidade.ATACANDO) {
            if (animacaoAtacando != null) {
                return animacaoAtacando.getKeyFrame(tempoEstado, true);
            } else {
                return getTextura();
            }
        } else if (estado == EstadoEntidade.LEVANDO_DANO) {
            if (animacaolevandoDano != null) {
                return animacaolevandoDano.getKeyFrame(tempoEstado, true);
            } else {
                return getTextura();
            }
        } else if (estado == EstadoEntidade.MORTO) {
            if (animacaomorrendo != null) {
                return animacaomorrendo.getKeyFrame(tempoEstado, false);
            } else {
                return getTextura();
            }
        } else if (estado == EstadoEntidade.PATRULHANDOMAPA) {
            if (animacaoAndando != null) {
                return animacaoAndando.getKeyFrame(tempoEstado, true);
            } else {
                return getTextura();
            }
        } else if (estado == EstadoEntidade.PERSEGUINDOJOGADOR) {
            if (animacaoAtacando != null) {
                return animacaoAtacando.getKeyFrame(tempoEstado, true);
            } else {
                return getTextura();
            }
        } else {
            return getTextura();
        }
    }

    public void atualizarAnimacao(float deltaTime) {
        tempoEstado += deltaTime;
    }

    public void carregarAnimacoes() {

    }

    public EntidadeAnimada(float posicaoX, float posicaoY, float altura, float largura, TextureRegion textura) {
        super(posicaoX, posicaoY, altura, largura, textura);
        this.estado = EstadoEntidade.NEUTRO;
    }

    @Override
    public void aoColidir(Entidade outra) {
    }

    @Override
    public void atualizar(float deltaTime) {

    }

    @Override
    public void desenhar(SpriteBatch batch) {
    }

    public void setEstado(EstadoEntidade estado) {
        if (this.estado != estado) {
            this.tempoEstado = 0f;
        }
        this.estado = estado;
    }

    public EstadoEntidade getEstado() {
        return estado;
    }

}
