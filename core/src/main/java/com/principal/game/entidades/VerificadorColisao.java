package com.principal.game.entidades;
import java.util.List;
public class VerificadorColisao {
    public void verificarColisoesEntreTodos(List<Entidade> entidades) {
        for (int i = 0; i < entidades.size(); i++) {
            for (int j = i + 1; j < entidades.size(); j++) {
                Entidade entidadeA = entidades.get(i);
                Entidade entidadeB = entidades.get(j);

                if (entidadeA.estaColidindo(entidadeB)) {
                    entidadeA.aoColidir(entidadeB);  //os metodos de colisao vao sofrer alterações
                    entidadeB.aoColidir(entidadeA);
                }
            }
        }
    }
}
