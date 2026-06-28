package com.principal.game.entidades;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.principal.game.GerenciadorDePontos;
import com.badlogic.gdx.Input.Keys;

public class Jogador extends EntidadeAnimada {

    private int vidaJogador;
    private int pontos; // quando atacar e matar o inimigo vai receber pontos
    private GerenciadorDePontos gerenciadorDePontos;
    private boolean estaNoChao; // deve ser possivel fazer o jogador pular, porem n sei ainda como farei para
                                // testar
    // se esta no chao ou nao, mas coloquei a variavel aqui porque irei usar no
    // futuro.

    private boolean olhandoParaEsquerda;

    private float alturaPulo;
    private float velocidadeVertical;

    private Inimigo inimigoAlvoDoAtaque;
    private boolean danoJaAplicado;
    private static final float VELOCIDADEANDANDO = 800;
    private static final float VELOCIDADEENQUANTODESCE = 600f;

    @Override
    public void atualizar(float deltaTime) {
        atualizarAnimacao(deltaTime);
        pegarInput(deltaTime);
        atualizarPulo(deltaTime);

        if (getEstado() == EstadoEntidade.ATACANDO && animacaoAtacandoTerminou() && !danoJaAplicado) { // testa se a
                                                                                                       // animacao ja
                                                                                                       // acabou pra
                                                                                                       // aplicar o dano
            if (inimigoAlvoDoAtaque != null) {
                inimigoAlvoDoAtaque.levarDano(1);

                // se o inimigo morreu com esse golpe, soma os pontos dele
                if (inimigoAlvoDoAtaque.getEstado() == EstadoEntidade.MORTO) {
                    gerenciadorDePontos.adicionarPontos(inimigoAlvoDoAtaque.getPontosPorDerrota());
                    pontos = gerenciadorDePontos.getPontuacao();
                }
            }
            danoJaAplicado = true;
        }

        if (getPosicaoX() < 0) {
            setPosicaoX(0);
        }
    }

    public boolean jogadorMorreu() {
        if (getEstado() == EstadoEntidade.MORTO && animacaoMorrendoTerminou()) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void desenhar(SpriteBatch batch) {
        TextureRegion frameatual = getFrameAtual();
        if (olhandoParaEsquerda && !frameatual.isFlipX()) { // muda a direcao do sprite se tiver apertando pra esquerda
                                                            // e testa se ja n deu um flip antes para n ficar dando flip
                                                            // toda hora
            frameatual.flip(true, false);
        } else if (!olhandoParaEsquerda && frameatual.isFlipX()) {
            frameatual.flip(true, false);
        }

        batch.draw(frameatual, getPosicaoX(), getPosicaoY() + alturaPulo, getLargura(), getAltura());
    }

    @Override
    public void carregarAnimacoes() {
        TextureRegion[] framesAndando = {
                new TextureRegion(new Texture("Rash_Run_1.png")),
                new TextureRegion(new Texture("Rash_Run_2.png")),
                new TextureRegion(new Texture("Rash_Run_3.png")),
                new TextureRegion(new Texture("Rash_Run_4.png")),
                new TextureRegion(new Texture("Rash_Run_5.png")),
                new TextureRegion(new Texture("Rash_Run_6.png")),
                new TextureRegion(new Texture("Rash_Run_7.png")),
                new TextureRegion(new Texture("Rash_Run_8.png")),
                new TextureRegion(new Texture("Rash_Run_9.png")),
                new TextureRegion(new Texture("Rash_Run_10.png")),
                new TextureRegion(new Texture("Rash_Run_11.png")),
                new TextureRegion(new Texture("Rash_Run_12.png")),
                new TextureRegion(new Texture("Rash_Run_13.png")),
                new TextureRegion(new Texture("Rash_Run_14.png")),

        };
        setAnimacaoAndando(new Animation<>(0.1f, framesAndando));

        TextureRegion[] framesPulando = {
                new TextureRegion(new Texture("RashPulando (1).png")),
                new TextureRegion(new Texture("RashPulando (2).png")),
                new TextureRegion(new Texture("RashPulando (3).png")),
                new TextureRegion(new Texture("RashPulando (4).png")),
                new TextureRegion(new Texture("RashPulando (5).png")),
                new TextureRegion(new Texture("RashPulando (6).png")),
                new TextureRegion(new Texture("RashPulando (7).png")),

        };
        setAnimacaoPulando(new Animation<>(0.15f, framesPulando));

        TextureRegion[] framesAtacando = {
                new TextureRegion(new Texture("RushSocando (1).png")),
                new TextureRegion(new Texture("RushSocando (2).png")),
                new TextureRegion(new Texture("RushSocando (3).png")),
                new TextureRegion(new Texture("RushSocando (4).png")),
                new TextureRegion(new Texture("RushSocando (5).png")),
                new TextureRegion(new Texture("RushSocando (6).png")),
                new TextureRegion(new Texture("RushSocando (7).png")),
                new TextureRegion(new Texture("RushSocando (8).png")),
                new TextureRegion(new Texture("RushSocando (9).png")),
                new TextureRegion(new Texture("RushSocando (10).png")),
                new TextureRegion(new Texture("RushSocando (11).png")),
                new TextureRegion(new Texture("RushSocando (12).png")),
                new TextureRegion(new Texture("RushSocando (13).png")),

        };
        setAnimacaoAtacando(new Animation<>(0.06f, framesAtacando));

        TextureRegion[] framesApanhando = {
                new TextureRegion(new Texture("RashApanhando (1).png")),
                new TextureRegion(new Texture("RashApanhando (2).png")),
                new TextureRegion(new Texture("RashApanhando (3).png")),
                new TextureRegion(new Texture("RashApanhando (4).png")),
                new TextureRegion(new Texture("RashApanhando (5).png")),
                new TextureRegion(new Texture("RashApanhando (6).png")),
                new TextureRegion(new Texture("RashApanhando (6).png")),

        };
        setLevandoDano(new Animation<>(0.1f, framesApanhando));

        TextureRegion[] framesMorrendo = {
                new TextureRegion(new Texture("RashMorrendo (1).png")),
                new TextureRegion(new Texture("RashMorrendo (2).png")),
                new TextureRegion(new Texture("RashMorrendo (3).png")),
                new TextureRegion(new Texture("RashMorrendo (4).png")),
                new TextureRegion(new Texture("RashMorrendo (5).png")),
                new TextureRegion(new Texture("RashMorrendo (6).png")),
                new TextureRegion(new Texture("RashMorrendo (7).png")),
                new TextureRegion(new Texture("RashMorrendo (8).png")),
                new TextureRegion(new Texture("RashMorrendo (9).png")),
                new TextureRegion(new Texture("RashMorrendo (10).png")),
                new TextureRegion(new Texture("RashMorrendo (11).png")),
                new TextureRegion(new Texture("RashMorrendo (12).png")),
                new TextureRegion(new Texture("RashMorrendo (13).png")),
                new TextureRegion(new Texture("RashMorrendo (14).png")),
                new TextureRegion(new Texture("RashMorrendo (15).png")),
                new TextureRegion(new Texture("RashMorrendo (16).png")),
                new TextureRegion(new Texture("RashMorrendo (17).png")),
                new TextureRegion(new Texture("RashMorrendo (18).png")),
                new TextureRegion(new Texture("RashMorrendo (19).png")),

        };
        setMorrendo(new Animation<>(0.12f, framesMorrendo));

    }

    @Override
    public void aoColidir(Entidade outra) {
        if (getEstado() == EstadoEntidade.ATACANDO && outra instanceof Inimigo) {
            this.inimigoAlvoDoAtaque = (Inimigo) outra;
        }
    }

    public void pegarInput(float deltaTime) {
        boolean jogadorMoveu = false;
        boolean estaAtacando;
        boolean estaTomandoDano;

        if (getEstado() == EstadoEntidade.ATACANDO && !animacaoAtacandoTerminou()) {
            estaAtacando = true;
        } else {
            estaAtacando = false;
        }

        if (getEstado() == EstadoEntidade.LEVANDO_DANO && !animacaoLevandoDanoTerminou()) {
            estaTomandoDano = true;

        } else {
            estaTomandoDano = false;
        }

        if (!estaAtacando && !estaTomandoDano && getEstado() != EstadoEntidade.MORTO) {
            if (Gdx.input.isKeyPressed(Keys.A)) {
                setPosicaoX(getPosicaoX() - VELOCIDADEANDANDO * deltaTime);
                jogadorMoveu = true;
                olhandoParaEsquerda = true;
            }
            if (Gdx.input.isKeyPressed(Keys.D)) {
                setPosicaoX(getPosicaoX() + VELOCIDADEANDANDO * deltaTime);
                jogadorMoveu = true;
                olhandoParaEsquerda = false;
            }
        }

        if (Gdx.input.isKeyJustPressed(Keys.Z)) {
            setEstado(EstadoEntidade.ATACANDO);
            inimigoAlvoDoAtaque = null;
            danoJaAplicado = false;
        }

        if ((getEstado() != EstadoEntidade.ATACANDO || animacaoAtacandoTerminou())
                && (getEstado() != EstadoEntidade.LEVANDO_DANO || animacaoLevandoDanoTerminou())
                && getEstado() != EstadoEntidade.MORTO) {
            if (estaNoChao == false) {
                setEstado(EstadoEntidade.PULANDO);
            } else if (jogadorMoveu) {
                setEstado(EstadoEntidade.ANDANDO);
            } else {
                setEstado(EstadoEntidade.NEUTRO);
            }
        }

        if (Gdx.input.isKeyJustPressed(Keys.X)) {
            pular();
        }

        if (Gdx.input.isKeyJustPressed(Keys.L)) {
            levarDano(10); // teste do dano
        }
        if (Gdx.input.isKeyJustPressed(Keys.M)) {
            setEstado(EstadoEntidade.MORTO);// teste de morte
        }

    }

    public void pular() {
        if (estaNoChao == true) {
            alturaPulo = 0;
            velocidadeVertical = 400f;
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
        // logica de como fazer a movimentação pelo o eixo y e simular uma gravidade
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
        if (vidaJogador > 0) {
            setEstado(EstadoEntidade.LEVANDO_DANO);
        } else {
            vidaJogador = 0;
            setEstado(EstadoEntidade.MORTO);
        }
    }

    public int getVida() {
        return vidaJogador;
    }

    public int getPontuacao() {
        return pontos;
    }

    public Jogador(float posicaoX, float posicaoY, float altura, float largura) {
        super(posicaoX, posicaoY, altura, largura, new TextureRegion(new Texture("RashNeutro.png")));
        this.vidaJogador = 100;
        this.pontos = 0;    
        this.gerenciadorDePontos = new GerenciadorDePontos();
        this.estaNoChao = true;
        carregarAnimacoes();

    }
}