package br.iff.ipoo.trabalhoacademico;

public class Minicurso extends Trabalho {
    private String justificativa;
    private int duracaoHoras;

    public Minicurso(String titulo, String situacaoAvaliacao, Autor[] autores, Autor autorResponsavel, String justificativa, int duracaoHoras) {
        super(titulo, situacaoAvaliacao, autores, autorResponsavel);
        this.justificativa = justificativa;
        this.duracaoHoras = duracaoHoras;
    }

    @Override
    public String getTipoTrabalho() {
        return "Minicurso";
    }

    public String getJustificativa() {
        return justificativa;
    }

    public void setJustificativa(String justificativa) {
        this.justificativa = justificativa;
    }

    public int getDuracaoHoras() {
        return duracaoHoras;
    }

    public void setDuracaoHoras(int duracaoHoras) {
        this.duracaoHoras = duracaoHoras;
    }
}

