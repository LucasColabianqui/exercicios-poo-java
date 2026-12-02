package br.iff.ipoo.trabalhoacademico;

public abstract class Trabalho {
    private String titulo;
    private String situacaoAvaliacao;
    private Autor[] autores;
    private Autor autorResponsavel;

    public Trabalho(String titulo, String situacaoAvaliacao, Autor[] autores, Autor autorResponsavel) {
        this.titulo = titulo;
        this.situacaoAvaliacao = situacaoAvaliacao;
        this.autores = autores;
        this.autorResponsavel = autorResponsavel;
    }

    public abstract String getTipoTrabalho();

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getSituacaoAvaliacao() {
        return situacaoAvaliacao;
    }

    public void setSituacaoAvaliacao(String situacaoAvaliacao) {
        this.situacaoAvaliacao = situacaoAvaliacao;
    }

    public Autor[] getAutores() {
        return autores;
    }

    public void setAutores(Autor[] autores) {
        this.autores = autores;
    }

    public Autor getAutorResponsavel() {
        return autorResponsavel;
    }

    public void setAutorResponsavel(Autor autorResponsavel) {
        this.autorResponsavel = autorResponsavel;
    }
}


