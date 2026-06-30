package com.principal.game.entidades;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;

public class GerenciadorInimigos {
    private List<Inimigo> inimigos;
    private List<Item> itensDropados;
    private Jogador jogador;
    private GerenciadorAudio audio;

    public void setAudio(GerenciadorAudio audio) {
        this.audio = audio;
    }

    public GerenciadorInimigos(Jogador jogador) {
        this.inimigos = new ArrayList<Inimigo>();
        this.itensDropados = new ArrayList<Item>();
        this.jogador = jogador;
        audio = new GerenciadorAudio();
    }

    public void trocarJogador(Jogador novoJogador) {
        this.jogador = novoJogador;
        for (int i = 0; i < inimigos.size(); i++) {
            if (inimigos.get(i) instanceof Ratao) {
                ((Ratao) inimigos.get(i)).definirAlvo(novoJogador);
            } else if (inimigos.get(i) instanceof Porcao) {
                ((Porcao) inimigos.get(i)).definirAlvo(novoJogador);
            }
        }
    }

    public void verificarColisaoComMapa(VerificadorColisao verificador,
            TiledMapTileLayer camada) {
        for (int i = 0; i < inimigos.size(); i++) {
            verificador.verificarColisaoComMapa(inimigos.get(i), camada);
        }
    }

    public void spawnFase(int numFase) {
        for (int i = 0; i < inimigos.size(); i++) {
            inimigos.get(i).dispose();
        }

        for (int i = 0; i < itensDropados.size(); i++) {
            itensDropados.get(i).dispose();
        }

        inimigos.clear();
        itensDropados.clear();
        switch (numFase) {
            case 1:
                Ratao r1 = new Ratao(512, 768, 60, 40, null, audio);
                r1.definirAlvo(jogador);
                inimigos.add(r1);
                Ratao r2 = new Ratao(1278, 766, 60, 40, null, audio);
                r2.definirAlvo(jogador);
                inimigos.add(r2);
                Ratao r3 = new Ratao(1916, 766, 60, 40, null, audio);
                r3.definirAlvo(jogador);
                inimigos.add(r3);
                Ratao r4 = new Ratao(2306, 378, 60, 40, null, audio);
                r4.definirAlvo(jogador);
                inimigos.add(r4);
                Ratao r5 = new Ratao(3074, 764, 60, 40, null, audio);
                r5.definirAlvo(jogador);
                inimigos.add(r5);
                Ratao r6 = new Ratao(3898, 320, 60, 40, null, audio);
                r6.definirAlvo(jogador);
                inimigos.add(r6);
                Ratao r7 = new Ratao(4032, 756, 60, 40, null, audio);
                r7.definirAlvo(jogador);
                inimigos.add(r7);
                Ratao r8 = new Ratao(1909, 506, 60, 40, null, audio);
                r8.definirAlvo(jogador);
                inimigos.add(r8);
                break;
            case 2:
                Ratao r9 = new Ratao(1366, 770, 60, 40, null, audio);
                r9.definirAlvo(jogador);
                inimigos.add(r9);
                Ratao r10 = new Ratao(2892, 768, 60, 40, null, audio);
                r10.definirAlvo(jogador);
                inimigos.add(r10);
                Ratao r11 = new Ratao(3720, 508, 60, 40, null, audio);
                r11.definirAlvo(jogador);
                inimigos.add(r11);
                Ratao r12 = new Ratao(3440, 244, 60, 40, null, audio);
                r12.definirAlvo(jogador);
                inimigos.add(r12);
                Ratao r13 = new Ratao(2535, 252, 60, 40, null, audio);
                r13.definirAlvo(jogador);
                inimigos.add(r13);
                Porcao boss = new Porcao(1464, 252, 80, 60, null, audio);
                boss.definirAlvo(jogador);
                inimigos.add(boss);
                break;
            default:
                Ratao rd = new Ratao(512, 768, 60, 40, null, audio);
                rd.definirAlvo(jogador);
                inimigos.add(rd);
                break;
        }
    }

    public void atualizar(float deltaTime) {
        for (int i = 0; i < inimigos.size(); i++) {
            inimigos.get(i).atualizar(deltaTime);
        }
        for (int i = 0; i < itensDropados.size(); i++) {
            itensDropados.get(i).atualizar(deltaTime);
        }
    }

    public void desenhar(SpriteBatch batch) {
        for (int i = 0; i < inimigos.size(); i++) {
            inimigos.get(i).desenhar(batch);
        }
        for (int i = 0; i < itensDropados.size(); i++) {
            itensDropados.get(i).desenhar(batch);
        }
    }

    public void removerMortos() {
        Iterator<Inimigo> iteradorInimigos = inimigos.iterator();
        while (iteradorInimigos.hasNext()) {
            Inimigo inimigo = iteradorInimigos.next();
            if (inimigo.getEstado() == EstadoEntidade.MORTO && inimigo.animacaoMorrendoTerminou()) {
                inimigo.getAudios().tocarInimigoMorreu();
                jogador.adicionarPontos(inimigo.getPontosPorDerrota());
                sortearDrop(inimigo.getPosicaoX(), inimigo.getPosicaoY());

                inimigo.dispose();
                iteradorInimigos.remove();
            }
        }

        Iterator<Item> iteradorItens = itensDropados.iterator();
        while (iteradorItens.hasNext()) {
            Item item = iteradorItens.next();
            if (item.getEstado() == EstadoEntidade.MORTO) {
                item.dispose();
                iteradorItens.remove();
            }
        }
    }

    private void sortearDrop(float x, float y) {
        double sorteio = Math.random();
        if (sorteio < 0.25) {
            itensDropados.add(new Item(x, y, 20, 20, null, Item.TIPO_PONTOS));
        } else if (sorteio < 0.35) {
            itensDropados.add(new Item(x, y, 20, 20, null, Item.TIPO_VIDA));
        } else if (sorteio < 0.40) {
            itensDropados.add(new Item(x, y, 20, 20, null, Item.TIPO_KATANA));
        }
    }

    public void montarListaParaColisao(List<Entidade> lista) {
        lista.clear();
        lista.add(jogador);
        for (int i = 0; i < inimigos.size(); i++) {
            lista.add(inimigos.get(i));
        }
        for (int i = 0; i < itensDropados.size(); i++) {
            lista.add(itensDropados.get(i));
        }
    }

    public int getQuantidadeViva() {
        int count = 0;
        for (int i = 0; i < inimigos.size(); i++) {
            if (inimigos.get(i).getEstado() != EstadoEntidade.MORTO) {
                count++;
            }
        }
        return count;
    }

    public List<Inimigo> getInimigos() {
        return inimigos;
    }

    public void dispose() {
        for (int i = 0; i < inimigos.size(); i++) {
            inimigos.get(i).dispose();
        }

        for (int i = 0; i < itensDropados.size(); i++) {
            itensDropados.get(i).dispose();
        }

        inimigos.clear();
        itensDropados.clear();

        if (audio != null) {
            audio.dispose();
            audio = null;
        }
    }
}