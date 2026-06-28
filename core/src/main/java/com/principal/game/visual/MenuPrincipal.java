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

    
    //contrustor do menu
    public MenuPrincipal() {

        cameramenu = new OrthographicCamera();
        cameramenu.setToOrtho(false, 800,480);
        carimbamenu = new BitmapFont();
        imagemfundo = new Texture("battletoadsfundomenu.png");

    }


    //desenhador das coisas do menu
    public void desenhar(SpriteBatch batch) {

        batch.setProjectionMatrix(cameramenu.combined);
        
        batch.draw(imagemfundo, 0, 0, 800, 480);
        carimbamenu.draw(batch, "APERTE ESPACO PARA JOGAR ", 290, 150);   
        carimbamenu.setColor(Color.GREEN);
            

    }


    //verificador se o player apertou space
    public boolean deveIniciarJogo() {

        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            return true;
        }
        return false; 
    }


    //tira a galera toda do menu
    public void dispose() {

        carimbamenu.dispose();
        imagemfundo.dispose();
    }
}