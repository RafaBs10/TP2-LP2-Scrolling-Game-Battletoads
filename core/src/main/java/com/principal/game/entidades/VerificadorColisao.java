package com.principal.game.entidades;

import java.util.Iterator;
import java.util.List;

import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.Rectangle;

public class VerificadorColisao {

    private static final int TAMANHO_TILE = 64;

    public void verificarColisoesEntreTodos(List<Entidade> entidades) {
        for (int i = 0; i < entidades.size(); i++) {
            Entidade entidadeA = entidades.get(i);

            for (int j = i + 1; j < entidades.size(); j++) {
                Entidade entidadeB = entidades.get(j);

                if (entidadeA.estaColidindo(entidadeB)) {
                    entidadeA.aoColidir(entidadeB);
                    entidadeB.aoColidir(entidadeA);
                }
            }
        }
    }

    public void verificarAtaqueDoJogador(Jogador jogador, List<Entidade> entidades) {
    if (!jogador.podeAplicarDano()) {
        return;
    }

    Rectangle hitboxAtaque = jogador.getHitboxAtaque();

    Iterator<Entidade> iterador = entidades.iterator();



    
    while (iterador.hasNext()) {
        Entidade entidadeAtual = iterador.next();

        if (entidadeAtual instanceof Inimigo) {
            Inimigo inimigo = (Inimigo) entidadeAtual;

            if (inimigo.getEstado() != EstadoEntidade.MORTO
                    && hitboxAtaque.overlaps(inimigo.getHitbox())) {

                jogador.aplicarDanoNoInimigo(inimigo);
                return;
            }
        }
    }
}

    public void verificarColisaoComMapa(Entidade entidade, TiledMapTileLayer camadaTiles) {

        // auxilio de IA: https://chatgpt.com/share/6a41a5ed-9e08-83e9-9f7b-f79a069f0d5a
        if (camadaTiles == null) {
            return;
        }

        entidade.atualizarHitbox();

        Rectangle hitbox = entidade.getHitbox();

        int tileInicialX = calcularTileInicialX(hitbox);
        int tileFinalX = calcularTileFinalX(hitbox, camadaTiles);

        int tileInicialY = calcularTileInicialY(hitbox);
        int tileFinalY = calcularTileFinalY(hitbox, camadaTiles);

        for (int y = tileInicialY; y <= tileFinalY; y++) {
            for (int x = tileInicialX; x <= tileFinalX; x++) {
                verificarColisaoComTile(entidade, camadaTiles, x, y);
            }
        }
    }

    private void verificarColisaoComTile(Entidade entidade, TiledMapTileLayer camadaTiles, int x, int y) {
        TiledMapTileLayer.Cell celula = camadaTiles.getCell(x, y);

        if (celula == null || celula.getTile() == null) {
            return;
        }

        int idTile = celula.getTile().getId();

        if (!tileEhSolido(idTile)) {
            return;
        }

        Rectangle retanguloTile = criarRetanguloDoTile(x, y);
        Rectangle hitboxEntidade = entidade.getHitbox();

        if (hitboxEntidade.overlaps(retanguloTile)) {
            resolverSobreposicao(entidade, hitboxEntidade, retanguloTile);
            entidade.atualizarHitbox();
        }
    }

    private boolean tileEhSolido(int idTile) {
        if (idTile >= 9 && idTile <= 16) {
            return true;

        } else if (idTile == 18 || idTile == 19 || idTile == 20) {
            return true;

        } else if (idTile == 43 || idTile == 45) {
            return true;

        } else {
            return false;
        }
    }

    private Rectangle criarRetanguloDoTile(int x, int y) {
        return new Rectangle(
                x * TAMANHO_TILE,
                y * TAMANHO_TILE,
                TAMANHO_TILE,
                TAMANHO_TILE);
    }

    private void resolverSobreposicao(Entidade entidade, Rectangle hitboxEntidade, Rectangle retanguloTile) {
        float sobreposicaoEsquerda = hitboxEntidade.x + hitboxEntidade.width - retanguloTile.x;
        float sobreposicaoDireita = retanguloTile.x + retanguloTile.width - hitboxEntidade.x;

        float sobreposicaoBaixo = hitboxEntidade.y + hitboxEntidade.height - retanguloTile.y;
        float sobreposicaoCima = retanguloTile.y + retanguloTile.height - hitboxEntidade.y;

        float menorSobreposicaoHorizontal = Math.min(sobreposicaoEsquerda, sobreposicaoDireita);
        float menorSobreposicaoVertical = Math.min(sobreposicaoBaixo, sobreposicaoCima);

        if (menorSobreposicaoVertical < menorSobreposicaoHorizontal) {
            resolverColisaoVertical(entidade, sobreposicaoBaixo, sobreposicaoCima);
        } else {
            resolverColisaoHorizontal(entidade, sobreposicaoEsquerda, sobreposicaoDireita);
        }
    }

    private void resolverColisaoVertical(Entidade entidade, float sobreposicaoBaixo, float sobreposicaoCima) {
        if (sobreposicaoCima < sobreposicaoBaixo) {
            entidade.setPosicaoY(entidade.getPosicaoY() + sobreposicaoCima);
            entidade.aoTocarChao();
        } else {
            entidade.setPosicaoY(entidade.getPosicaoY() - sobreposicaoBaixo);
            entidade.aoBaterNoTeto();
        }
    }

    private void resolverColisaoHorizontal(Entidade entidade, float sobreposicaoEsquerda, float sobreposicaoDireita) {
        if (sobreposicaoEsquerda < sobreposicaoDireita) {
            entidade.setPosicaoX(entidade.getPosicaoX() - sobreposicaoEsquerda);
        } else {
            entidade.setPosicaoX(entidade.getPosicaoX() + sobreposicaoDireita);
        }
    }

    private int calcularTileInicialX(Rectangle hitbox) {
        int tileX = (int) (hitbox.x / TAMANHO_TILE) - 1;

        if (tileX < 0) {
            tileX = 0;
        }

        return tileX;
    }

    private int calcularTileFinalX(Rectangle hitbox, TiledMapTileLayer camadaTiles) {
        int tileX = (int) ((hitbox.x + hitbox.width) / TAMANHO_TILE) + 1;

        if (tileX >= camadaTiles.getWidth()) {
            tileX = camadaTiles.getWidth() - 1;
        }

        return tileX;
    }

    private int calcularTileInicialY(Rectangle hitbox) {
        int tileY = (int) (hitbox.y / TAMANHO_TILE) - 1;

        if (tileY < 0) {
            tileY = 0;
        }

        return tileY;
    }

    private int calcularTileFinalY(Rectangle hitbox, TiledMapTileLayer camadaTiles) {
        int tileY = (int) ((hitbox.y + hitbox.height) / TAMANHO_TILE) + 1;

        if (tileY >= camadaTiles.getHeight()) {
            tileY = camadaTiles.getHeight() - 1;
        }

        return tileY;
    }
}
