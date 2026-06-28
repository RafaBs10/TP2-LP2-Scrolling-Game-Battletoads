package com.principal.game.entidades;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class Porcao extends Inimigo {
    private float velocidadeX;
    private float velocidadePerseguicao;
    private Entidade alvo;
    private static final float RAIO_PERCEPCAO = 250f;
    private boolean olhandoEsquerda = false;

    public Porcao(float posicaoX, float posicaoY, float altura, float largura, TextureRegion textura) {
        super(posicaoX, posicaoY, altura, largura, textura, 5, 150); // 5 de vida, 150 pontos
        setEstado(EstadoEntidade.PATRULHANDOMAPA);
        this.velocidadeX = 120f;
        this.velocidadePerseguicao = 240f;
        carregarAnimacoes();
    }

    public void definirAlvo(Entidade alvo) {
        this.alvo = alvo;
    }

    @Override
    public void carregarAnimacoes() {
        // ATENÇÃO: Substitua os PNGs abaixo pelos sprites reais do Boss.
        // Deixei os do Ratão temporariamente para o seu jogo compilar sem fechar
        // sozinho.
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
                new TextureRegion(new Texture("rato/Hedgear_NewIdle_19_x02.png")), };
        setAnimacaoAndando(new Animation<>(0.1f, framesIdle));

        TextureRegion[] framesWalk = { new TextureRegion(new Texture("rato/Hedgear_NewForwardWalk_01_x03.png")) };
        setAnimacaoPulando(new Animation<>(0.1f, framesWalk));
        setAnimacaoAtacando(new Animation<>(0.07f, framesWalk));

        TextureRegion[] framesHit = { new TextureRegion(new Texture("rato/Hedgear_Hit_Right_to_Dazed_01_x02.png")) };
        setLevandoDano(new Animation<>(0.1f, framesHit));

        TextureRegion[] framesMorto = { new TextureRegion(new Texture("rato/Hedgear_Into_KnockDown_01_X2.png")) };
        setMorrendo(new Animation<>(0.15f, framesMorto));
    }

    @Override
    public void atualizar(float deltaTime) {
        atualizarAnimacao(deltaTime);

        if (getEstado() == EstadoEntidade.MORTO)
            return;
        if (getEstado() == EstadoEntidade.LEVANDO_DANO && !animacaoLevandoDanoTerminou())
            return;

        // Lógica de Fúria do Boss: se a vida chegar a 2, a velocidade dobra
        if (getVida() <= 2) {
            velocidadeX = (velocidadeX > 0) ? 240f : -240f;
            velocidadePerseguicao = 480f;
        }

        switch (getEstado()) {
            case PATRULHANDOMAPA:
                setPosicaoX(getPosicaoX() + (velocidadeX * deltaTime));
                if (getPosicaoX() >= getLimiteDireita() || getPosicaoX() <= getLimiteEsquerda()) {
                    velocidadeX = -velocidadeX;
                }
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
                        setPosicaoX(getPosicaoX() + (direcao * velocidadePerseguicao * deltaTime));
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
        boolean viraEsquerda = (getEstado() == EstadoEntidade.PERSEGUINDOJOGADOR) ? olhandoEsquerda : velocidadeX < 0;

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
            jogadorAtingido.levarDano(2); // Boss causa 2 de dano
        }
    }
}