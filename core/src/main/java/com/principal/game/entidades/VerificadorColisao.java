package com.principal.game.entidades;
import java.util.List;
import java.util.ListIterator;
public class VerificadorColisao {
        public void verificarColisoesEntreTodos(List<Entidade> entidades) {
        ListIterator<Entidade> iteradorA = entidades.listIterator();

        while (iteradorA.hasNext()) {
            Entidade entidadeA = iteradorA.next();
            int indiceAtual = iteradorA.nextIndex();

            ListIterator<Entidade> iteradorB = entidades.listIterator(indiceAtual);

            while (iteradorB.hasNext()) {
                Entidade entidadeB = iteradorB.next();

                if (entidadeA.estaColidindo(entidadeB)) {
                    entidadeA.aoColidir(entidadeB);
                    entidadeB.aoColidir(entidadeA);
                }
            }
        }
    }
}