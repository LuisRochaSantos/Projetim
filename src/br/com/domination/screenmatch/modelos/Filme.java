package br.com.domination.screenmatch.modelos;

import br.com.domination.screenmatch.calculos.Classificavel;

public class Filme extends Titulo implements Classificavel {
    private String Diretor;

    public String getDiretor() {
        return Diretor;
    }

    public void setDiretor(String diretor) {
        Diretor = diretor;
    }

    @Override
    public int getStars() {
        return (int) pegaMedia() / 2;
    }
}