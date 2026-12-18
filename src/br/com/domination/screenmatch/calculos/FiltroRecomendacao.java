package br.com.domination.screenmatch.calculos;

import br.com.domination.screenmatch.modelos.Filme;

public class FiltroRecomendacao {
    private String recomendacao;

    public void filtra(Classificavel classificavel){
        if (classificavel.getStars() >= 4){
            System.out.println("Listar entre os recomendados");
        } else if(classificavel.getStars() >= 2){
            System.out.println("Muito bem avaliado");
        }else {
            System.out.println("Coloque na sua lista para assistir depois");
        }

    }
}
