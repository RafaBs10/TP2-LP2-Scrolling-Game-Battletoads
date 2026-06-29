package com.principal.game.entidades;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;

public class GerenciadorAudio {

    private static Music musicaFundo;

    private static Sound somSoco;
    private static Sound somPulo;
    private static Sound somDano;
    private static Sound somInimigoMorreu;

    public static void carregar() {
        musicaFundo = Gdx.audio.newMusic(Gdx.files.internal("sons/musicaFundo.mp3"));
        musicaFundo.setLooping(true);
        musicaFundo.setVolume(0.4f);

        somSoco = Gdx.audio.newSound(Gdx.files.internal("sons/soco.mp3"));
        somPulo = Gdx.audio.newSound(Gdx.files.internal("sons/pulo.mp3"));
        somDano = Gdx.audio.newSound(Gdx.files.internal("sons/dano.mp3"));
        somInimigoMorreu = Gdx.audio.newSound(Gdx.files.internal("sons/inimigoMorrendo.mp3"));
    }

    public GerenciadorAudio(){
        carregar();
    }

    public static void tocarMusicaFundo() {
        if (musicaFundo != null && !musicaFundo.isPlaying()) {
            musicaFundo.play();
        }
    }

    public static void pararMusicaFundo() {
        if (musicaFundo != null) {
            musicaFundo.stop();
        }
    }

    public static void tocarSoco() {
        if (somSoco != null) {
            somSoco.play(0.8f);
        }
    }

    public static void tocarPulo() {
        if (somPulo != null) {
            somPulo.play(0.8f);
        }
    }

    public static void tocarDano() {
        if (somDano != null) {
            somDano.play(0.8f);
        }
    }

    public static void tocarInimigoMorreu() {
        if (somInimigoMorreu != null) {
            somInimigoMorreu.play(0.8f);
        }
    }

    public static void dispose() {
        if (musicaFundo != null) {
            musicaFundo.dispose();
        }

        if (somSoco != null) {
            somSoco.dispose();
        }

        if (somPulo != null) {
            somPulo.dispose();
        }

        if (somDano != null) {
            somDano.dispose();
        }

        if (somInimigoMorreu != null) {
            somInimigoMorreu.dispose();
        }
    }
}