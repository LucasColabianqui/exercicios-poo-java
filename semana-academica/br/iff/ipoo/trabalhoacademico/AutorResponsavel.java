package br.iff.ipoo.trabalhoacademico;

public class AutorResponsavel extends Autor {
    private String email;
    private String senha;

    public AutorResponsavel(String nome, String telefone, String cpf, String matricula, String email, String senha) {
        super(nome, telefone, cpf, matricula);
        this.email = email;
        this.senha = senha;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}

