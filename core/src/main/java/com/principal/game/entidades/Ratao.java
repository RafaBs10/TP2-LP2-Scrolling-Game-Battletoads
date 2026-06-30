package com.principal.game.entidades;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class Ratao extends Inimigo {

    private float velocidadeX;
    private float velocidadePerseguicao;
    private Entidade alvo;
    private static final float RAIO_PERCEPCAO = 80f; // Se tiver mt roubado com a IA achando inimigo rapido, muda esse
                                                     // valo ai

    private boolean olhandoEsquerda = false;
    private float tempoAteProximoAtaque;
    private static final float TEMPO_ENTRE_ATAQUES = 0.5f;

    public void definirAlvo(Entidade alvo) {
        this.alvo = alvo;
    }

    public Ratao(float posicaoX, float posicaoY, float altura, float largura, TextureRegion textura, GerenciadorAudio audio) {
        super(posicaoX, posicaoY, altura, largura, textura, 3, 50, audio);
        setEstado(EstadoEntidade.PATRULHANDOMAPA);
        this.velocidadeX = 100f; // Velocidade base de patrulha
        this.velocidadePerseguicao = 200f; // Velocidade fixa dobrada para perseguição
        carregarAnimacoes();
    }

    @Override
    public void carregarAnimacoes() {
        TextureRegion[] framesIdle = {
                new TextureRegion(new Texture("rato/Hedgear_NewIdle_01_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_NewIdle_03_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_NewIdle_05_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_NewIdle_07_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_NewIdle_09_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_NewIdle_11_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_NewIdle_13_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_NewIdle_15_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_NewIdle_17_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_NewIdle_19_x02.png")),
        };
        setanimacaoParado(new Animation<>(0.1f, framesIdle));

        TextureRegion[] framesWalk = {
                new TextureRegion(new Texture("rato/Hedgear_NewForwardWalk_01_x03.png")),
                new TextureRegion(new Texture("rato/Hedgear_NewForwardWalk_04_x03.png")),
                new TextureRegion(new Texture("rato/Hedgear_NewForwardWalk_07_x03.png")),
                new TextureRegion(new Texture("rato/Hedgear_NewForwardWalk_10_x03.png")),
                new TextureRegion(new Texture("rato/Hedgear_NewForwardWalk_13_x03.png")),
                new TextureRegion(new Texture("rato/Hedgear_NewForwardWalk_16_x03.png")),
        };
        setAnimacaoAndando(new Animation<>(0.1f, framesWalk));

        TextureRegion[] framesAtaque = {
                new TextureRegion(new Texture("rato/Hedgear_Attack_Chop_01_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_Attack_Chop_03_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_Attack_Chop_05_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_Attack_Chop_07_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_Attack_Chop_09_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_Attack_Chop_11_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_Attack_Chop_13_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_Attack_Chop_15_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_Attack_Chop_17_x01.png")),
                new TextureRegion(new Texture("rato/Hedgear_Attack_Chop_18_x01.png")),
                new TextureRegion(new Texture("rato/Hedgear_Attack_Chop_19_x01.png")),
                new TextureRegion(new Texture("rato/Hedgear_Attack_Chop_20_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_Attack_Chop_22_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_Attack_Chop_24_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_Attack_Chop_26_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_Attack_Chop_28_x01.png")),
                new TextureRegion(new Texture("rato/Hedgear_Attack_Chop_29_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_Attack_Chop_31_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_Attack_Chop_33_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_Attack_Chop_35_x02.png")),
        };
        setAnimacaoAtacando(new Animation<>(0.07f, framesAtaque));

        TextureRegion[] framesHit = {
                new TextureRegion(new Texture("rato/Hedgear_Hit_Right_to_Dazed_01_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_Hit_Right_to_Dazed_03_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_Hit_Right_to_Dazed_05_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_Hit_Right_to_Dazed_07_x02.png")),
                new TextureRegion(new Texture("rato/Hedgear_Hit_Right_to_Dazed_09_x02.png")),
        };
        setLevandoDano(new Animation<>(0.1f, framesHit));

        TextureRegion[] framesMorto = {
                new TextureRegion(new Texture("rato/Hedgear_Into_KnockDown_01_X2.png")),
                new TextureRegion(new Texture("rato/Hedgear_Into_KnockDown_03_X2.png")),
                new TextureRegion(new Texture("rato/Hedgear_Into_KnockDown_05_X2.png")),
                new TextureRegion(new Texture("rato/Hedgear_Into_KnockDown_07_X2.png")),
        };
        setMorrendo(new Animation<>(0.15f, framesMorto));
    }

    @Override
    public void atualizar(float deltaTime) { // qual estado do rato
        aplicarGravidade(deltaTime); // adiciona essa linha
        atualizarAnimacao(deltaTime);

        if (tempoAteProximoAtaque > 0) {
            tempoAteProximoAtaque -= deltaTime;
        }

        atualizarAnimacao(deltaTime);

        if (getEstado() == EstadoEntidade.MORTO) {
            return;
        }

        if (getEstado() == EstadoEntidade.LEVANDO_DANO && !animacaoLevandoDanoTerminou()) {
            return;
        }

        switch (getEstado()) {
            case PATRULHANDOMAPA:
                setPosicaoX(getPosicaoX() + (velocidadeX * deltaTime));
                // inverte direção ao bater nos limites
                if (getPosicaoX() >= getLimiteDireita() || getPosicaoX() <= getLimiteEsquerda()) {
                    velocidadeX = -velocidadeX;
                }
                // mathabs é pra ignorar o valor do resultado da operação, porque se for
                // negativo o resultado nao vai entrar na condição
                if (alvo != null && Math.abs(getPosicaoX() - alvo.getPosicaoX()) <= RAIO_PERCEPCAO) {
                    setEstado(EstadoEntidade.PERSEGUINDOJOGADOR);
                }
                break;

            case PERSEGUINDOJOGADOR:
                if (alvo != null) {
                    float diferenca = alvo.getPosicaoX() - getPosicaoX();
                    olhandoEsquerda = diferenca < 0;
                    if (Math.abs(diferenca) < velocidadePerseguicao * deltaTime) {
                        setPosicaoX(alvo.getPosicaoX());
                    } else {
                        float direcao = Math.signum(diferenca);
                        float novissimaPosicaoX = getPosicaoX() + (direcao * velocidadePerseguicao * deltaTime);
                        setPosicaoX(novissimaPosicaoX);
                    }
                    // volta para patrulha se jogador sair do alcance
                    if (Math.abs(diferenca) > RAIO_PERCEPCAO * 1.5f) {
                        setEstado(EstadoEntidade.PATRULHANDOMAPA);
                    }
                }
                break;

            default:
                break;
        }
    }

    @Override
    public void desenhar(SpriteBatch batch) {
        TextureRegion frame = getFrameAtual();
        boolean viraEsquerda;

        if (getEstado() == EstadoEntidade.PERSEGUINDOJOGADOR) {
            viraEsquerda = olhandoEsquerda;
        } else {
            viraEsquerda = velocidadeX < 0;
        }
        if (viraEsquerda) {
            if (!frame.isFlipX())
                frame.flip(true, false);
        } else {
            if (frame.isFlipX())
                frame.flip(true, false);
        }

        batch.draw(frame, getPosicaoX(), getPosicaoY(), getLargura(), getAltura());
    }

    @Override
    public void aoColidir(Entidade outraEntidade) {
        if (outraEntidade instanceof Jogador) {
            Jogador jogadorAtingido = (Jogador) outraEntidade;

            if (jogadorAtingido.getEstado() == EstadoEntidade.ATACANDO) {
                return;
            }

            if (tempoAteProximoAtaque <= 0) {
                jogadorAtingido.levarDano(1);
                tempoAteProximoAtaque = TEMPO_ENTRE_ATAQUES;
            }

        }
    }
}