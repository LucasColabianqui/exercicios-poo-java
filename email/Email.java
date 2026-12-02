public class Email {
    String assunto;
    String mensagem;
    Destinatario destinatario;
    Destinatario destinatario2;
    Anexo vetor[];

    public Email(String assunto, String mensagem, Destinatario destinatario, Destinatario destinatario2) {
        this.assunto = assunto;
        this.mensagem = mensagem;
        this.destinatario = destinatario;
        this.destinatario2 = destinatario2;
        this.vetor = new Anexo[3];
    }

    public boolean anexarArquivo(int tamanhoCalc) {
        return tamanhoCalc < 50000;
    }

    public int calcularTamanho() {
        int tamanhoCalc = 0;
        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] != null) {
                tamanhoCalc += vetor[i].getTamanho();
            }
        }
        return tamanhoCalc;
    }

    public void imprimir() {
        int tamanhoTotal = calcularTamanho();
        int cont = 0;
        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] != null) {
                cont++;
            }
        }
        System.out.println("O tamanho total é " + tamanhoTotal + " bytes. A quantidade de anexos é: " + cont);
    }
}
