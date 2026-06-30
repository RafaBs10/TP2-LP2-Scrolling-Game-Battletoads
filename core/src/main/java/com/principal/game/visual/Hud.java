package com.principal.game.visual;

import com.badlogic.gdx.Gdx;
<<<<<<< HEAD
//import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
//import com.badlogic.gdx.graphics.Pixmap;
=======
import com.badlogic.gdx.graphics.OrthographicCamera;
>>>>>>> b6c09e8ce92232be64a5391c07483bcf57eab580
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.principal.game.entidades.Jogador;

public class Hud {

    OrthographicCamera cameraexclusiva;
    BitmapFont carimbahud;
    Jogador player;
    Texture barraPreta;

    public Hud(Jogador player) {
        cameraexclusiva = new OrthographicCamera();
        cameraexclusiva.setToOrtho(false, 800, 480);
        carimbahud = new BitmapFont();
        this.player = player;

        barraPreta = new Texture(Gdx.files.internal("barra.png"));
    }

    public void desenhar(SpriteBatch batch) {
        batch.setProjectionMatrix(cameraexclusiva.combined);

        batch.draw(barraPreta, 0, 450);

        carimbahud.draw(batch, String.format("%06d", player.getPontuacao()), 20, 472);

        int coracoes = player.getVida() / 20;
        String hud = "";
        for (int i = 0; i < 5; i++) {
            if (i < coracoes) {
                hud += "<3 ";
            } else {
                hud += "< ";
            }
        }
        carimbahud.draw(batch, hud, 110, 472);
    }

    public void dispose() {
        carimbahud.dispose();
        barraPreta.dispose();
    }
}