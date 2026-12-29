package br.com.alura.screenmatch.screenmatch.model;

public class Serie extends Titulo {
    private int temporadas;
    private boolean ativa;
    private int episodiosTemporada;
    private int minutosEpisodio;

    public Serie(String nome, int anoDeLancamento) {
        super(nome, anoDeLancamento);
    }


    public int getTemporadas() {
        return temporadas;
    }

    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }

    public int getEpisodiosPorTemporada() {
        return episodiosTemporada;
    }

    public void setEpisodiosPorTemporada(int episodiosPorTemporada) {
        this.episodiosTemporada = episodiosPorTemporada;
    }

    public int getMinutosPorEpisodio() {
        return minutosEpisodio;
    }

    public void setMinutosPorEpisodio(int minutosPorEpisodio) {
        this.minutosEpisodio = minutosPorEpisodio;
    }

    @Override
    public int getDuracaoEmMinutos() {
        return temporadas * episodiosTemporada * minutosEpisodio;
    }

    @Override
    public String toString() {
        return "Série: " + getNome() + "(" + this.getAnoDeLancamento() + ")";
    }
}
