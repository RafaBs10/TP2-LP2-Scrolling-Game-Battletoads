package com.principal.game.visual;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class TelaGameOver {

    OrthographicCamera cameraover;
    Texture imagemover;
    BitmapFont carimbaover;

    private float tempoPiscar = 0f;
    private boolean textoVisivel = true;

    // construtor do gameover
    public TelaGameOver() {

        cameraover = new OrthographicCamera();
        cameraover.setToOrtho(false, 800, 480);

        carimbaover = new BitmapFont();
        carimbaover.getData().setScale(2f);

        imagemover = new Texture("telas/battletoadsfundogameover.png");

    }

    // desenhador das coisas do gameover
    public void desenhar(SpriteBatch batch) {

        // atualiza o piscar
        tempoPiscar += Gdx.graphics.getDeltaTime();
        if (tempoPiscar >= 0.5f) {
            textoVisivel = !textoVisivel;
            tempoPiscar = 0f;
        }

        batch.setProjectionMatrix(cameraover.combined);

        batch.draw(imagemover, 0, 0, 800, 480);

        if (textoVisivel) {

            // sombra preta atras para destacar no fundo vermelho
            carimbaover.setColor(0f, 0f, 0f, 1f);
            carimbaover.draw(batch, "APERTE ENTER PARA TENTAR NOVAMENTE", 102, 280);

            // texto amarelo brilhante 
            carimbaover.setColor(Color.YELLOW);
            carimbaover.draw(batch, "APERTE ENTER PARA TENTAR NOVAMENTE", 100, 276);
        }

    }

    // verificador se o player apertou enter
    public boolean deveReiniciar() {

        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
            return true;
        }
        return false;

    }

    // tira a galera toda do gameover
    public void dispose() {

        carimbaover.dispose();
        imagemover.dispose();

    }
}