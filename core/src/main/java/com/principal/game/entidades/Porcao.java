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
    private static final float TEMPO_ENTRE_ATAQUES = 0.5f;
    private float tempoAteProximoAtaque;

    public Porcao(float posicaoX, float posicaoY, float altura, float largura, TextureRegion textura,
            GerenciadorAudio audio) {
        super(posicaoX, posicaoY, altura, largura, textura, 5, 150, audio); // 5 de vida, 150 pontos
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
        TextureRegion[] framesIdle = {
                new TextureRegion(new Texture("porco/Porkshank_Idle_01_x03.png")),
                new TextureRegion(new Texture("porco/PorkShank_Idle_04_x03.png")),
                new TextureRegion(new Texture("porco/PorkShank_Idle_07_x03.png")),
                new TextureRegion(new Texture("porco/PorkShank_Idle_10_x03.png")),
                new TextureRegion(new Texture("porco/Porkshank_Idle_13_x03.png")),
                new TextureRegion(new Texture("porco/PorkShank_Idle_16_x03.png")),
                new TextureRegion(new Texture("porco/PorkShank_Idle_19_x03.png")),
                new TextureRegion(new Texture("porco/PorkShank_Idle_22_x03.png")),
                new TextureRegion(new Texture("porco/Porkshank_Idle_25_x03.png")),
                new TextureRegion(new Texture("porco/PorkShank_Idle_28_x03.png")),
                new TextureRegion(new Texture("porco/PorkShank_Idle_31_x03.png")),
                new TextureRegion(new Texture("porco/PorkShank_Idle_34_x03.png")),
                new TextureRegion(new Texture("porco/PorkShank_Idle_37_x03.png")),
                new TextureRegion(new Texture("porco/Porkshank_Idle_40_x03.png")),
                new TextureRegion(new Texture("porco/PorkShank_Idle_43_x03.png")),
        };
        setanimacaoParado(new Animation<>(0.1f, framesIdle));

        TextureRegion[] framesWalk = {
                new TextureRegion(new Texture("porco/PorkShank_WalkCycle_01_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_WalkCycle_03_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_WalkCycle_05_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_WalkCycle_07_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_WalkCycle_09_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_WalkCycle_11_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_WalkCycle_13_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_WalkCycle_15_x03.png")),
                new TextureRegion(new Texture("porco/PorkShank_WalkCycle_18_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_WalkCycle_20_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_WalkCycle_22_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_WalkCycle_24_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_WalkCycle_26_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_WalkCycle_28_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_WalkCycle_30_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_WalkCycle_32_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_WalkCycle_34_x03.png")),
                new TextureRegion(new Texture("porco/PorkShank_WalkCycle_37_x02.png")),
        };
        setAnimacaoAndando(new Animation<>(0.1f, framesWalk));

        TextureRegion[] framesAtaque = {
                new TextureRegion(new Texture("porco/Porkshank_4PunchAttack_01_x01.png")),
                new TextureRegion(new Texture("porco/Porkshank_4PunchAttack_02_x01.png")),
                new TextureRegion(new Texture("porco/Porkshank_4PunchAttack_03_x01.png")),
                new TextureRegion(new Texture("porco/Porkshank_4PunchAttack_04_x01.png")),
                new TextureRegion(new Texture("porco/Porkshank_4PunchAttack_05_x01.png")),
                new TextureRegion(new Texture("porco/Porkshank_4PunchAttack_06_x02.png")),
                new TextureRegion(new Texture("porco/Porkshank_4PunchAttack_08_x03.png")),
                new TextureRegion(new Texture("porco/Porkshank_4PunchAttack_11_x02.png")),
                new TextureRegion(new Texture("porco/Porkshank_4PunchAttack_13_x02.png")),
                new TextureRegion(new Texture("porco/Porkshank_4PunchAttack_15_x02.png")),
                new TextureRegion(new Texture("porco/Porkshank_4PunchAttack_17_x02.png")),
                new TextureRegion(new Texture("porco/Porkshank_4PunchAttack_19_x02.png")),
                new TextureRegion(new Texture("porco/Porkshank_4PunchAttack_21_x03.png")),
                new TextureRegion(new Texture("porco/Porkshank_4PunchAttack_24_x01.png")),
                new TextureRegion(new Texture("porco/Porkshank_4PunchAttack_25_x02.png")),
                new TextureRegion(new Texture("porco/Porkshank_4PunchAttack_27_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_29_x04.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_33_x03.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_36_x04.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_40_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_42_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_44_x01.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_45_x01.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_46_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_48_x03.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_51_x04.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_55_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_57_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_59_x03.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_62_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_64_x01.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_65_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_67_x03.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_70_x05.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_75_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_77_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_79_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_81_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_83_x04.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_87_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_89_x04.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_93_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_95_x03.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_98_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_100_x04.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_104_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_106_x06.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_112_x04.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_116_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_118_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_120_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_122_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_124_x01.png")),
                new TextureRegion(new Texture("porco/PorkShank_4PunchAttack_125_x02.png")),
        };
        setAnimacaoAtacando(new Animation<>(0.05f, framesAtaque));

        TextureRegion[] framesHit = {
                new TextureRegion(new Texture("porco/PorkShank_RightHit_01_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_RightHit_03_x01.png")),
                new TextureRegion(new Texture("porco/PorkShank_RightHit_04_x01.png")),
                new TextureRegion(new Texture("porco/PorkShank_RightHit_05_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_RightHit_07_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_RightHit_09_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_RightHit_11_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_RightHit_13_x01.png")),
                new TextureRegion(new Texture("porco/PorkShank_RightHit_14_x01.png")),
                new TextureRegion(new Texture("porco/PorkShank_RightHit_15_x01.png")),
                new TextureRegion(new Texture("porco/PorkShank_RightHit_17_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_RightHit_19_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_RightHit_21_x01.png")),
                new TextureRegion(new Texture("porco/PorkShank_RightHit_22_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_RightHit_24_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_RightHit_26_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_RightHit_28_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_RightHit_30_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_RightHit_32_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_RightHit_34_x02.png")),
                new TextureRegion(new Texture("porco/PorkShank_RightHit_36_x01.png")),
        };
        setLevandoDano(new Animation<>(0.1f, framesHit));

        TextureRegion[] framesMorto = {
                new TextureRegion(new Texture("porco/Porkshank_death_01_X04.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_05_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_06_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_08_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_10_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_12_X04.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_16_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_18_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_19_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_21_X03.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_24_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_26_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_28_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_30_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_31_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_32_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_34_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_36_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_38_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_40_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_42_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_44_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_46_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_48_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_49_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_50_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_51_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_52_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_53_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_54_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_55_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_57_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_59_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_61_X03.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_64_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_66_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_68_X04.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_72_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_74_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_76_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_77_X03.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_80_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_81_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_82_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_83_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_84_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_85_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_86_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_87_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_88_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_90_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_91_X04.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_95_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_96_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_97_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_98_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_99_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_100_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_101_X04.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_105_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_106_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_108_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_109_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_111_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_113_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_115_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_116_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_118_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_120_X04.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_124_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_126_X03.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_129_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_131_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_133_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_135_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_137_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_139_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_141_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_142_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_143_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_144_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_145_X16.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_146_X03.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_149_X03.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_152_X03.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_155_X04.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_161_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_163_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_165_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_167_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_169_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_171_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_173_X03.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_176_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_178_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_179_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_181_X08.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_189_X03.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_192_X03.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_195_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_197_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_199_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_201_X03.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_204_X04.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_208_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_210_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_212_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_214_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_215_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_216_X01.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_217_X02.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_219_X03.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_222_X03.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_225_X03.png")),
                new TextureRegion(new Texture("porco/Porkshank_death_228_X04.png")),
        };
        setMorrendo(new Animation<>(0.05f, framesMorto));
    }

    @Override
    public void atualizar(float deltaTime) {
        aplicarGravidade(deltaTime);
        atualizarAnimacao(deltaTime);

        if (tempoAteProximoAtaque > 0) {
            tempoAteProximoAtaque -= deltaTime;
        }

        if (getEstado() == EstadoEntidade.MORTO) {
            return;
        }
        if (getEstado() == EstadoEntidade.LEVANDO_DANO && !animacaoLevandoDanoTerminou()) {
            return;
        }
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
                    // so abandona se o jogador estiver muito longe
                    if (Math.abs(diferenca) > RAIO_PERCEPCAO * 3f) {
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

            // Se o jogador estiver batendo, o boss não dá dano de contato
            if (jogadorAtingido.getEstado() == EstadoEntidade.ATACANDO) {
                return;
            }

            // Só dá os 2 de dano se o cooldown do boss estiver zerado
            if (tempoAteProximoAtaque <= 0) {
                jogadorAtingido.levarDano(2);
                tempoAteProximoAtaque = TEMPO_ENTRE_ATAQUES; // Reseta o cronômetro
            }
        }
    }
}