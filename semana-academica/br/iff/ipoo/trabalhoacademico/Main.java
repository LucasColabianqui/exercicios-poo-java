package br.iff.ipoo.trabalhoacademico;

public class Main {
    public static void main(String[] args) {
        
        Autor autor1 = new Autor("Lucas", "1234-5678", "111.222.333-44", "001");
        Autor autor2 = new Autor("Paulo", "9876-5432", "555.666.777-88", "002");
        AutorResponsavel autorResponsavel = new AutorResponsavel("Matheus Eduardo", "1122-3344", "999.888.777-66", "003", "teste@example.com", "senha123");

        Autor[] autores = new Autor[3]; 
        
        autores[0] = autor1;
        autores[1] = autor2;
        autores[2] = autorResponsavel;
        
        Tema tema = new Tema("Sistemas de Informação", "Alta");

        Artigo artigo = new Artigo("Aprendizado de Máquina", "Avaliando", autores, autorResponsavel, "Resumo sobre aprendizado de máquina.");

        Minicurso minicurso = new Minicurso("Introdução a POO", "Avaliando", autores, autorResponsavel, "A importância da POO.", 4);

        Palestra palestra = new Palestra("Futuro da Tecnologia", "Aprovado", autores, autorResponsavel, "Objetivo de discutir inovações tecnológicas.");

        System.out.println("Temar: " + tema.getNome());
        System.out.println("Relevância: " + tema.getRelevancia());
        System.out.println();
        
        System.out.println("Trabalho 1:");
        System.out.println("Tipo: " + artigo.getTipoTrabalho());
        System.out.println("Título: " + artigo.getTitulo());
        System.out.println("Situação: " + artigo.getSituacaoAvaliacao());
        System.out.println("Resumo: " + artigo.getResumo());
        System.out.println();

        System.out.println("Trabalho 2:");
        System.out.println("Tipo: " + minicurso.getTipoTrabalho());
        System.out.println("Título: " + minicurso.getTitulo());
        System.out.println("Situação: " + minicurso.getSituacaoAvaliacao());
        System.out.println("Justificativa: " + minicurso.getJustificativa());
        System.out.println("Duração: " + minicurso.getDuracaoHoras() + " horas");
        System.out.println();

        System.out.println("Trabalho 3:");
        System.out.println("Tipo: " + palestra.getTipoTrabalho());
        System.out.println("Título: " + palestra.getTitulo());
        System.out.println("Situação: " + palestra.getSituacaoAvaliacao());
        System.out.println("Objetivo: " + palestra.getObjetivo());
    }
}

