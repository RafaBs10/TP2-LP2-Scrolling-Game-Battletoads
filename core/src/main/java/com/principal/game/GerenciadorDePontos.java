package com.principal.game;

//classe que cuida da pontuacao do jogador

public class GerenciadorDePontos {

    private int pontuacao;

    // comeca do zero
    public GerenciadorDePontos() {
        this.pontuacao = 0;
    }

    // soma pontos, usado quando o jogador derrota um inimigo
    public void adicionarPontos(int pontos) {
        if (pontos > 0) {
            this.pontuacao += pontos;
        }
    }

    // pega quanto o jogador tem de pontos no momento
    public int getPontuacao() {
        return pontuacao;
    }

    // zera a pontuacao, usado quando reinicia o jogo
    public void resetar() {
        this.pontuacao = 0;
    }
}