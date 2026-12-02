# ☕ Exercícios de Programação Orientada a Objetos em Java

Exercícios e avaliações da disciplina de Programação Orientada a Objetos do Instituto Federal Fluminense (IFF). Cada pasta é um programa independente que modela um pequeno domínio com classes, encapsulamento, herança e polimorfismo.

![Execução de dois dos exercícios](docs/execucao.png)

## 📂 Exercícios

| Pasta | Domínio | Conceitos praticados |
|---|---|---|
| [`semana-academica`](semana-academica) | Trabalhos submetidos a uma semana acadêmica (artigos, minicursos e palestras), com autores e temas | Classe abstrata `Trabalho`, herança, especialização de `Autor` em `AutorResponsavel`, pacotes |
| [`heranca-funcionarios`](heranca-funcionarios) | Pessoas de uma empresa: fornecedor, empregado, administrador e vendedor, cada um com seu cálculo de salário ou saldo | Hierarquia de herança em dois níveis e sobrescrita de métodos |
| [`midia`](midia) | Cadastro de CDs e DVDs com um controlador que registra e lista as mídias | Classe abstrata `Midia`, polimorfismo e `ArrayList` |
| [`eventos`](eventos) | Cursos e palestras de um sistema de eventos | Classe abstrata `Evento`, herança e coleção de eventos |
| [`voos`](voos) | Voo com aeronave e reserva de assentos para passageiros, impedindo assento duplicado | Associação entre classes, vetores e regras de negócio |
| [`email`](email) | E-mail com destinatários e anexos, somando o tamanho total | Composição e agregação |
| [`empresa`](empresa) | Cadastro de funcionário com cálculo de salário | Encapsulamento com atributos privados, getters e setters |

## ▶️ Como rodar

Requer o JDK 17 ou mais recente. Exemplo com a Semana Acadêmica:

```bash
cd semana-academica
javac -d out $(find . -name "*.java")
java -cp out br.iff.ipoo.trabalhoacademico.Main
```

Nas pastas sem pacote (`midia`, `eventos`, `voos`, `email`), a classe principal é `Main`:

```bash
cd voos
javac -d out *.java
java -cp out Main
```

## 🛠️ Tecnologias

Java · Programação Orientada a Objetos
