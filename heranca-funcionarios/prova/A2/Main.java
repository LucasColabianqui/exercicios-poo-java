package prova.A2;

public class Main {
	public static void main(String[] args) {
		Pessoa pessoa = new Pessoa("João", "Rua A", "123456789");
		Fornecedor fornecedor = new Fornecedor("Fornecedor X", "Rua B", "987654321", 1000.0, 300.0);
		Empregado empregado = new Empregado("Maria", "Rua C", "555555555", 1, 3000.0, 10.0);
		Administrador administrador = new Administrador("Carlos", "Rua D", "444444444", 2, 5000.0, 15.0, 500.0);
        Vendedor vendedor = new Vendedor("Ana", "Rua E", "333333333", 3, 2500.0, 10.0, 20000.0, 5.0);
		
		System.out.println("Pessoa: " + pessoa.getNome());
		System.out.println("Fornecedor saldo: " + fornecedor.calcularSaldo());
		System.out.println("Empregado Salário: " + empregado.calcularSalario());
		System.out.println("Administrador Salário: " + administrador.calcularSalario());
        System.out.println("Vendedor Salário: " + vendedor.calcularSalario());
	}
}
