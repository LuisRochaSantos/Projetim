import br.com.domination.screenmatch.calculos.CalculadoradeTempo;
import br.com.domination.screenmatch.calculos.FiltroRecomendacao;
import br.com.domination.screenmatch.modelos.Filme;
import br.com.domination.screenmatch.modelos.Serie;

void main() {
    Filme filmizinpogchamp = new Filme();
    Serie serie = new Serie();
    Filme filme = new Filme();

    filmizinpogchamp.setNome("Beetlejuice");
    filmizinpogchamp.setDatadelancamento(1980);
    filmizinpogchamp.setDuracaoemminutos(60);
    filmizinpogchamp.setNota(4.5);
    filmizinpogchamp.setIncluso(true);

    filme.setNome("Halloween");
    filme.setDatadelancamento(1980);
    filme.setDuracaoemminutos(60);
    filme.setNota(4.5);
    filme.setIncluso(true);

    serie.setNome("The Witcher");
    serie.setAtiva(false);
    serie.setTemporadas(2);
    serie.setEpisodios(10);
    serie.setMinutosporepisodio(90);
    serie.setNota(4.5);
    serie.setIncluso(true);

    System.out.println("Tempo de Serie: " + serie.getDuracaoemminutos());

    CalculadoradeTempo calculadora = new CalculadoradeTempo();
    calculadora.Inclui(filmizinpogchamp);
    calculadora.Inclui(filme);
    calculadora.Inclui(serie);
    System.out.println(calculadora.getTempoTotal());

    FiltroRecomendacao filtro = new FiltroRecomendacao();
    filtro.filtra(filmizinpogchamp);
}
