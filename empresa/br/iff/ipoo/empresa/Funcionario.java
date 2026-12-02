package br.iff.ipoo.empresa;

public class Funcionario {
	private int matricula;
	private String nome;
	private double salario;
	private String funcao;
	private int quantidadeAnos;
	
	public int getMatricula() {
		return matricula;
	}
	public void setMatricula(int matricula) {
		this.matricula = matricula;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public double getSalario() {
		return salario;
	}
	public void setSalario(double salario) {
		this.salario = salario + (salario * 0.1 * quantidadeAnos);
	}
	public String getFuncao() {
		return funcao;
	}
	public void setFuncao(String funcao) {
		this.funcao = funcao;
	}
	public int getQuantidadeAnos() {
	    return quantidadeAnos;
	}
	public void setQuantidadeAnos(int quantidadeAnos) {
	    this.quantidadeAnos = quantidadeAnos;
	}
}
