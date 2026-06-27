package com.principal.game.visual;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.principal.game.entidades.Jogador;

public class Hud {

    OrthographicCamera cameraexclusiva;
    BitmapFont carimbahud;
    Jogador player;
    FitViewport vizualização;

    //construtor do hud
    public Hud(Jogador player){
        cameraexclusiva = new OrthographicCamera();
        //seta a camera,lente,posicao
        cameraexclusiva.setToOrtho(false, 800, 480);
        carimbahud = new BitmapFont();

        this.player = player;
    }


    //funcao que desenha o hud
  public void desenhar(SpriteBatch batch) {


    //ajusta as parada para ficar alinhada com a camera
    batch.setProjectionMatrix(cameraexclusiva.combined);

    int vida = player.getVida(); 
    int pontos = player.getPontuacao(); 

    carimbahud.draw(batch, "Vida: " + vida, 20, 460);       
    carimbahud.draw(batch, "Pontos: " + pontos, 20, 430);   
}
    

public void dipose(){
    carimbahud.dispose();
}
    
}
