package br.com.domination.screenmatch.modelos;

public class Serie extends Titulo{
    private int temporadas;
    private int episodios;
    private boolean ativa;
    private int minutosporepisodio;

    public int getTemporadas() {
        return temporadas;
    }

    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }

    public int getEpisodios() {
        return episodios;
    }

    public void setEpisodios(int episodios) {
        this.episodios = episodios;
    }

    public boolean getAtiva() {
        return ativa;
    }

    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }

    public int getMinutosporepisodio() {
        return minutosporepisodio;
    }

    public void setMinutosporepisodio(int minutosporepisodio) {
        this.minutosporepisodio = minutosporepisodio;
    }

    @Override
    public int getDuracaoemminutos() {
        return temporadas*minutosporepisodio*episodios;
    }
}
