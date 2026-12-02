package br.iff.ipoo.trabalhoacademico;

public class Palestra extends Trabalho {
    private String objetivo;

    public Palestra(String titulo, String situacaoAvaliacao, Autor[] autores, Autor autorResponsavel, String objetivo) {
        super(titulo, situacaoAvaliacao, autores, autorResponsavel);
        this.objetivo = objetivo;
    }

    @Override
    public String getTipoTrabalho() {
        return "Palestra";
    }

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }
}

