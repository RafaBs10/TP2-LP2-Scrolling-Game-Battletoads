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

    
    //contrustor do gameover
    public TelaGameOver() {

        cameraover= new OrthographicCamera();
        cameraover.setToOrtho(false, 800,480);
        carimbaover = new BitmapFont();
        imagemover = new Texture("battletoadsfundogameover.png");

    }


    //desenhador das coisas do gameover
    public void desenhar(SpriteBatch batch) {

        batch.setProjectionMatrix(cameraover.combined);
        
        batch.draw(imagemover, 0, 0, 800, 480);
        
        carimbaover.draw(batch, "APERTE ENTER PARA TENTAR NOVAMENTE", 250, 150);   
        carimbaover.setColor(Color.RED);
            

    }


    //verificador se o player apertou enter
    public boolean deveReiniciar() {

        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
            return true;
        }
        return false; 
    }


    //tira a galera toda do menu
    public void dispose() {

        carimbaover.dispose();
        imagemover.dispose();
    }
}