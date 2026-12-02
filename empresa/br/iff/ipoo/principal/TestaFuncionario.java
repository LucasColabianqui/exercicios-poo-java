package br.iff.ipoo.principal;

import br.iff.ipoo.empresa.*;

public class TestaFuncionario {
	public static void main(String[] args) {
		Funcionario f = new Funcionario();
		
		f.setMatricula(20241);
        f.setNome("Joao da Silva");
        f.setFuncao("DEV");
        f.setQuantidadeAnos(2);
        f.setSalario(2000);
        System.out.println(f.getNome());
        System.out.println("Função: " + f.getFuncao());
        System.out.println(f.getSalario());
		
		//3-Como TestaFuncionario está no mesmo pacote que Funcionario, devido ao modificador default,  
		//ela pode acessar os atributos diretamente :))
		
		//4-Quando TestaFuncionario é movido para o pacote br.iff.ipoo.principal, 
		//a classe não terá mais acesso direto aos atributos de Funcionario, 
		//pois o modificador default limita o acesso apenas dentro do mesmo pacote :/.
		
		//5-Não, essa não é uma boa prática de programação. Ao tornar os atributos públicos, 
		//é exposto internamente os detalhes da implementação da classe para qualquer parte do seu código. 
		//Isso pode levar a diversos problemas como perda de encapsulamento, aumento do acoplamento e 
		//Dificuldade em garantir a consistência dos dados :c.
		
		//6- Por conta do import <_> .
		
		//7- Por causa do princípio do encapsulamento. 
		//Agora, a classe TestaFuncionario não consegue mais acessar os atributos diretamente, 
		//resultando em um erro de compilação.
		
		//9- Quando eu tentei acessar diretamente o atributo f.salario = 123, um erro de compilação ocorreu, 
		//pois os atributos são privados '-'.
        
        //10- Se quantidadeAnos não estivesse encapsulado, qualquer classe teria acesso a ele,
        //podendo assim modificar esse valor de forma inadequada, comprometendo a integridade do cálculo salarial.
		
	}
}
