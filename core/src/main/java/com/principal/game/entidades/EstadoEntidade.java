package com.principal.game.Entidades;

public enum EstadoEntidade {
    NEUTRO,
    ANDANDO,
    PULANDO,
    ATACANDO,
    LEVANDO_DANO,
    MORTO,
    PERSEGUINDOJOGADOR, // estados exclusivos para os inimigos
    PATRULHANDOMAPA, // estados exclusivos para os inimigos
}
