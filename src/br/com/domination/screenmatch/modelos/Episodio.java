package br.com.domination.screenmatch.modelos;

import br.com.domination.screenmatch.calculos.Classificavel;

public class Episodio implements Classificavel {
    private int numero;
    private String nome;
    private Serie serie;
    private int Totalvizualizacoes;

    public int getTotalvizualizacoes() {
        return Totalvizualizacoes;
    }

    public void setTotalvizualizacoes(int totalvizualizacoes) {
        Totalvizualizacoes = totalvizualizacoes;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Serie getSerie() {
        return serie;
    }

    public void setSerie(Serie serie) {
        this.serie = serie;
    }

    @Override
    public int getStars() {
        if (getTotalvizualizacoes() >= 100){
            return 4;
        }else{
            return 3;
        }
    }
}
