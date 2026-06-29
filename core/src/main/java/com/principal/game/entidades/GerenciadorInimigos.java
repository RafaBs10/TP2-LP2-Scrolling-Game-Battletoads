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

    public GerenciadorInimigos(Jogador jogador) {
        this.inimigos = new ArrayList<Inimigo>();
        this.itensDropados = new ArrayList<Item>();
        this.jogador = jogador;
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
        inimigos.clear();
        itensDropados.clear();
        switch (numFase) {
            case 1:
                Ratao r1 = new Ratao(400, 96, 60, 40, null);
                r1.definirAlvo(jogador);
                inimigos.add(r1);
                Ratao r2 = new Ratao(700, 96, 60, 40, null);
                r2.definirAlvo(jogador);
                inimigos.add(r2);
                break;
            case 2:
                Ratao r3 = new Ratao(400, 96, 60, 40, null);
                r3.definirAlvo(jogador);
                inimigos.add(r3);
                Ratao r4 = new Ratao(700, 96, 60, 40, null);
                r4.definirAlvo(jogador);
                inimigos.add(r4);
                Porcao boss = new Porcao(1000, 96, 80, 60, null);
                boss.definirAlvo(jogador);
                inimigos.add(boss);
                break;
            default:
                Ratao rd = new Ratao(400, 96, 60, 40, null);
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
                jogador.adicionarPontos(inimigo.getPontosPorDerrota());
                sortearDrop(inimigo.getPosicaoX(), inimigo.getPosicaoY());
                iteradorInimigos.remove();
            }
        }

        Iterator<Item> iteradorItens = itensDropados.iterator();
        while (iteradorItens.hasNext()) {
            Item item = iteradorItens.next();
            if (item.getEstado() == EstadoEntidade.MORTO) {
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
        // 60% nao dropa nada, nao entra em nenhum if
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
}