package br.iff.ipoo.trabalhoacademico;

public class Artigo extends Trabalho {
    private String resumo;

    public Artigo(String titulo, String situacaoAvaliacao, Autor[] autores, Autor autorResponsavel, String resumo) {
        super(titulo, situacaoAvaliacao, autores, autorResponsavel);
        this.resumo = resumo;
    }

    @Override
    public String getTipoTrabalho() {
        return "Artigo";
    }

    public String getResumo() {
        return resumo;
    }

    public void setResumo(String resumo) {
        this.resumo = resumo;
    }
}


