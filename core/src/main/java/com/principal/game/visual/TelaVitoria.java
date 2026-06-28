package com.principal.game.visual;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class TelaVitoria {

    OrthographicCamera cameravitoria;
    Texture imagemvitoria;
    BitmapFont carimbavitoria;

    public TelaVitoria() {
        cameravitoria = new OrthographicCamera();
        cameravitoria.setToOrtho(false, 800, 480);
        carimbavitoria = new BitmapFont();
        // Troque pelo nome da sua imagem de vitória
        imagemvitoria = new Texture("battletoadsfundovitoria.png"); 
    }

    public void desenhar(SpriteBatch batch) {
        batch.setProjectionMatrix(cameravitoria.combined);
        
        batch.draw(imagemvitoria, 0, 0, 800, 480);
        
        carimbavitoria.setColor(Color.YELLOW); 
        carimbavitoria.draw(batch, "VOCE VENCEU!", 330, 200); 
        
        carimbavitoria.setColor(Color.WHITE);
        carimbavitoria.draw(batch, "APERTE ENTER PARA VOLTAR AO MENU", 250, 150);
    }

    public boolean deveVoltarAoMenu() {
        return Gdx.input.isKeyJustPressed(Input.Keys.ENTER);
    }

    public void dispose() {
        carimbavitoria.dispose();
        imagemvitoria.dispose();
    }
}