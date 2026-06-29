package com.principal.game.entidades;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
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
    private Rectangle hitboxAtaque;
private static final float ALCANCE_ATAQUE = 60f;



private boolean temKatana = false;
private int contadorDanoComKatana = 0;

public void ativarKatana() {
    temKatana = true;
    contadorDanoComKatana = 0;
}

public boolean temKatana() {
    return temKatana;
}

public void restaurarVida(int quantidade) {
    vidaJogador += quantidade;
}

    private float velocidadeVertical;

    private Inimigo inimigoAlvoDoAtaque;
    private boolean danoJaAplicado;
    private static final float VELOCIDADEANDANDO = 500f;
    private static final float VELOCIDADEENQUANTODESCE = 500f;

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
                inimigoAlvoDoAtaque.levarDano(40);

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

        batch.draw(frameatual, getPosicaoX(), getPosicaoY(), getLargura(), getAltura());
    }

    @Override
    public void carregarAnimacoes() {
        TextureRegion[] framesAndando = {
                new TextureRegion(new Texture("sapo/Rash_Run_1.png")),
                new TextureRegion(new Texture("sapo/Rash_Run_2.png")),
                new TextureRegion(new Texture("sapo/Rash_Run_3.png")),
                new TextureRegion(new Texture("sapo/Rash_Run_4.png")),
                new TextureRegion(new Texture("sapo/Rash_Run_5.png")),
                new TextureRegion(new Texture("sapo/Rash_Run_6.png")),
                new TextureRegion(new Texture("sapo/Rash_Run_7.png")),
                new TextureRegion(new Texture("sapo/Rash_Run_8.png")),
                new TextureRegion(new Texture("sapo/Rash_Run_9.png")),
                new TextureRegion(new Texture("sapo/Rash_Run_10.png")),
                new TextureRegion(new Texture("sapo/Rash_Run_11.png")),
                new TextureRegion(new Texture("sapo/Rash_Run_12.png")),
                new TextureRegion(new Texture("sapo/Rash_Run_13.png")),
                new TextureRegion(new Texture("sapo/Rash_Run_14.png")),

        };
        setAnimacaoAndando(new Animation<>(0.05f, framesAndando));

        TextureRegion[] framesPulando = {
                new TextureRegion(new Texture("sapo/RashPulando (1).png")),
                new TextureRegion(new Texture("sapo/RashPulando (2).png")),
                new TextureRegion(new Texture("sapo/RashPulando (3).png")),
                new TextureRegion(new Texture("sapo/RashPulando (4).png")),
                new TextureRegion(new Texture("sapo/RashPulando (5).png")),
                new TextureRegion(new Texture("sapo/RashPulando (6).png")),
                new TextureRegion(new Texture("sapo/RashPulando (7).png")),

        };

        setAnimacaoPulando(new Animation<>(0.15f, framesPulando));

        TextureRegion[] framesAtacando = {
                new TextureRegion(new Texture("sapo/RushSocando (1).png")),
                new TextureRegion(new Texture("sapo/RushSocando (2).png")),
                new TextureRegion(new Texture("sapo/RushSocando (3).png")),
                new TextureRegion(new Texture("sapo/RushSocando (4).png")),
                new TextureRegion(new Texture("sapo/RushSocando (5).png")),
                new TextureRegion(new Texture("sapo/RushSocando (6).png")),
                new TextureRegion(new Texture("sapo/RushSocando (7).png")),
                new TextureRegion(new Texture("sapo/RushSocando (8).png")),
                new TextureRegion(new Texture("sapo/RushSocando (9).png")),
                new TextureRegion(new Texture("sapo/RushSocando (10).png")),
                new TextureRegion(new Texture("sapo/RushSocando (11).png")),
                new TextureRegion(new Texture("sapo/RushSocando (12).png")),
                new TextureRegion(new Texture("sapo/RushSocando (13).png")),

        };
        setAnimacaoAtacando(new Animation<>(0.06f, framesAtacando));

        TextureRegion[] framesApanhando = {
                new TextureRegion(new Texture("sapo/RashApanhando (1).png")),
                new TextureRegion(new Texture("sapo/RashApanhando (2).png")),
                new TextureRegion(new Texture("sapo/RashApanhando (3).png")),
                new TextureRegion(new Texture("sapo/RashApanhando (4).png")),
                new TextureRegion(new Texture("sapo/RashApanhando (5).png")),
                new TextureRegion(new Texture("sapo/RashApanhando (6).png")),
                new TextureRegion(new Texture("sapo/RashApanhando (6).png")),

        };
        setLevandoDano(new Animation<>(0.1f, framesApanhando));

        TextureRegion[] framesMorrendo = {
                new TextureRegion(new Texture("sapo/RashMorrendo (1).png")),
                new TextureRegion(new Texture("sapo/RashMorrendo (2).png")),
                new TextureRegion(new Texture("sapo/RashMorrendo (3).png")),
                new TextureRegion(new Texture("sapo/RashMorrendo (4).png")),
                new TextureRegion(new Texture("sapo/RashMorrendo (5).png")),
                new TextureRegion(new Texture("sapo/RashMorrendo (6).png")),
                new TextureRegion(new Texture("sapo/RashMorrendo (7).png")),
                new TextureRegion(new Texture("sapo/RashMorrendo (8).png")),
                new TextureRegion(new Texture("sapo/RashMorrendo (9).png")),
                new TextureRegion(new Texture("sapo/RashMorrendo (10).png")),
                new TextureRegion(new Texture("sapo/RashMorrendo (11).png")),
                new TextureRegion(new Texture("sapo/RashMorrendo (12).png")),
                new TextureRegion(new Texture("sapo/RashMorrendo (13).png")),
                new TextureRegion(new Texture("sapo/RashMorrendo (14).png")),
                new TextureRegion(new Texture("sapo/RashMorrendo (15).png")),
                new TextureRegion(new Texture("sapo/RashMorrendo (16).png")),
                new TextureRegion(new Texture("sapo/RashMorrendo (17).png")),
                new TextureRegion(new Texture("sapo/RashMorrendo (18).png")),
                new TextureRegion(new Texture("sapo/RashMorrendo (19).png")),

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

        if (Gdx.input.isKeyJustPressed(Keys.J)&& !estaAtacando && !estaTomandoDano && getEstado() != EstadoEntidade.MORTO) {

    setEstado(EstadoEntidade.ATACANDO);
    inimigoAlvoDoAtaque = null;
    danoJaAplicado = false;

    if (getAudios() != null) {
        getAudios().tocarSoco();
    }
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

        if (Gdx.input.isKeyJustPressed(Keys.SPACE) && getEstado()!= EstadoEntidade.MORTO ) {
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
            velocidadeVertical = 500f;
            estaNoChao = false;
            getAudios().tocarPulo();
            setEstado(EstadoEntidade.PULANDO);
        }
    }

    @Override
    public void atualizarHitbox() {
        getHitbox().set(getPosicaoX(), getPosicaoY(), getLargura(), getAltura());
    }

    public void atualizarPulo(float deltaTime) {
        velocidadeVertical -= VELOCIDADEENQUANTODESCE * deltaTime;
        setPosicaoY(getPosicaoY() + velocidadeVertical * deltaTime);
        estaNoChao = false;
    }

    public void adicionarPontos(int quantidade) {
        pontos += quantidade;
    }

    public void levarDano(int dano) {
         if (temKatana) {
        contadorDanoComKatana++;
        if (contadorDanoComKatana >= 2) {
            temKatana = false;
            contadorDanoComKatana = 0;
        }
        return; 
    }
    this.vidaJogador -= dano;
    if (vidaJogador > 0) {
        setEstado(EstadoEntidade.LEVANDO_DANO);
    } else {
        vidaJogador = 0;
        setEstado(EstadoEntidade.MORTO);
    }

    getAudios().tocarDano();
    }

    public int getVida() {
        return vidaJogador;
    }

    public int getPontuacao() {
        return pontos;
    }

    @Override
    public void aoTocarChao() {
        velocidadeVertical = 0;
        estaNoChao = true;

        if (getEstado() == EstadoEntidade.PULANDO) {
            setEstado(EstadoEntidade.NEUTRO);
        }
    }

    @Override
    public void aoBaterNoTeto() {
        if (velocidadeVertical > 0) {
            velocidadeVertical = 0;
        }
    }

    

    public Rectangle getHitboxAtaque() {
    float Ataque;

    if (olhandoParaEsquerda) {
        Ataque = getPosicaoX() - ALCANCE_ATAQUE;
    } else {
        Ataque = getPosicaoX() + getLargura();
    }

    hitboxAtaque.set(Ataque,getPosicaoY(),ALCANCE_ATAQUE,getAltura());

    return hitboxAtaque;
}

public boolean podeAplicarDano() {
    if (getEstado() == EstadoEntidade.ATACANDO && danoJaAplicado == false) {
        return true;
    } else {
        return false;
    }
}

public void aplicarDanoNoInimigo(Inimigo inimigo) {
    if (podeAplicarDano()) {
        inimigo.levarDano(10);

        if (inimigo.getEstado() == EstadoEntidade.MORTO) {
            gerenciadorDePontos.adicionarPontos(inimigo.getPontosPorDerrota());
            pontos = gerenciadorDePontos.getPontuacao();
        }

        danoJaAplicado = true;
    }
}

    

    public Jogador(float posicaoX, float posicaoY, float altura, float largura) {
        super(posicaoX, posicaoY, altura, largura, new TextureRegion(new Texture("sapo/RashNeutro.png")));
        this.vidaJogador = 100;
        this.pontos = 0;
        this.gerenciadorDePontos = new GerenciadorDePontos();
        this.estaNoChao = true;
        this.hitboxAtaque = new Rectangle();
        carregarAnimacoes();

    }
}