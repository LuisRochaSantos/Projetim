package br.com.domination.screenmatch.modelos;

public class Titulo {
    String nome;
    private int datadelancamento;
    private double nota;
    private boolean Incluso;
    private double SomaDasAvaliacoes;
    int Quantidade;
    private int duracaoemminutos;

    void exibeFichaTecnica(){
        System.out.println("Ficha Tecnica");
        System.out.println("Nome do br.com.domination.screenmatch.modelos.Filme: " + nome);
        System.out.println("Nota: " + nota);
    }

    void avaliar(){
        SomaDasAvaliacoes += nota;
    }
    public double pegaMedia(){
        return Quantidade / SomaDasAvaliacoes;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getDatadelancamento() {
        return datadelancamento;
    }

    public void setDatadelancamento(int datadelancamento) {
        this.datadelancamento = datadelancamento;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public boolean isIncluso() {
        return Incluso;
    }

    public void setIncluso(boolean incluso) {
        this.Incluso = incluso;
    }

    public double getSomaDasAvaliacoes() {
        return SomaDasAvaliacoes;
    }

    public void setSomaDasAvaliacoes(double somaDasAvaliacoes) {
        SomaDasAvaliacoes = somaDasAvaliacoes;
    }

    public int getDuracaoemminutos() {
        return duracaoemminutos;
    }

    public void setDuracaoemminutos(int duracaoemminutos) {
        this.duracaoemminutos = duracaoemminutos;
    }

}
