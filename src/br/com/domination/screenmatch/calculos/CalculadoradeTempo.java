package br.com.domination.screenmatch.calculos;

import br.com.domination.screenmatch.modelos.Filme;
import br.com.domination.screenmatch.modelos.Serie;
import br.com.domination.screenmatch.modelos.Titulo;

public class CalculadoradeTempo {

    private int tempoTotal;

    public int getTempoTotal() {
        return tempoTotal;
    }

//    public void Inclui(Filme filme){
//        tempoTotal += filme.getDuracaoemminutos();
//
//    }
//    public void Inclui(Serie serie){
//        tempoTotal += serie.getDuracaoemminutos();
//    }

    public void Inclui(Titulo titulo){
        tempoTotal += titulo.getDuracaoemminutos();
    }
}
