public class Main {
    public static void main(String[] args) {
        Destinatario destinatario1 = new Destinatario("nome1", "endEmail1");
        Destinatario destinatario2 = new Destinatario("nome2", "endEmail2");

        Anexo anexo1 = new Anexo("txt1", ".com.br", 50);
        Anexo anexo2 = new Anexo("txt2", ".com.br", 20);
        Anexo anexo3 = new Anexo("txt3", ".com.br", 30);

        Email email1 = new Email("Assunto1", "mensagem1", destinatario1, destinatario2);
        email1.vetor[0] = anexo1;
        email1.vetor[1] = anexo2;
        email1.vetor[2] = anexo3;

        Email email2 = new Email("Assunto2", "mensagem2", destinatario1, destinatario2);
        email2.vetor[0] = anexo1;
        email2.vetor[1] = anexo2;
        email2.vetor[2] = anexo3;

        email1.imprimir();
        email2.imprimir();
    }
}

