package br.iff.ipoo.trabalhoacademico;

public class Tema {
    private String nome;
    private String relevancia;

    public Tema(String nome, String relevancia) {
        this.nome = nome;
        this.relevancia = relevancia;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getRelevancia() {
        return relevancia;
    }

    public void setRelevancia(String relevancia) {
        this.relevancia = relevancia;
    }
}

