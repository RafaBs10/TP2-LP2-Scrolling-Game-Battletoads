package com.principal.game.visual;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class MenuPrincipal {

    OrthographicCamera cameramenu;
    Texture imagemfundo;
    BitmapFont carimbamenu;

    private float tempoPiscar = 0f;
    private boolean textoVisivel = true;

    // construtor do menu
    public MenuPrincipal() {

        cameramenu = new OrthographicCamera();
        cameramenu.setToOrtho(false, 800, 480);

        carimbamenu = new BitmapFont();
        carimbamenu.getData().setScale(2f);
        carimbamenu.setColor(Color.GREEN);

        imagemfundo = new Texture("telas/menu_final.png");

    }

    // desenhador das coisas do menu
    public void desenhar(SpriteBatch batch) {

        // atualiza o piscar
        tempoPiscar += Gdx.graphics.getDeltaTime();
        if (tempoPiscar >= 0.5f) {
            textoVisivel = !textoVisivel;
            tempoPiscar = 0f;
        }

        batch.setProjectionMatrix(cameramenu.combined);

        // desenha o fundo
        batch.draw(imagemfundo, 0, 0, 800, 480);

        // desenha o texto piscante
        if (textoVisivel) {
            // sombra escura atras 
            carimbamenu.setColor(0f, 0.25f, 0f, 1f);
            carimbamenu.draw(batch, "APERTE ESPACO PARA JOGAR", 182, 353);

            // texto verde neon
            carimbamenu.setColor(Color.GREEN);
            carimbamenu.draw(batch, "APERTE ESPACO PARA JOGAR", 180, 355);
        }

    }

    // verificador se o player apertou space
    public boolean deveIniciarJogo() {

        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            return true;
        }
        return false;

    }

    // tira a galera toda do menu
    public void dispose() {

        carimbamenu.dispose();
        imagemfundo.dispose();

    }
}