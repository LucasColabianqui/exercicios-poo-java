public class Anexo {
    String tipoArquivo;
    String urlArquivo;
    int tamanhoArquivo;

    public Anexo(String tipoArquivo, String urlArquivo, int tamanhoArquivo) {
        this.tipoArquivo = tipoArquivo;
        this.urlArquivo = urlArquivo;
        this.tamanhoArquivo = tamanhoArquivo;
    }

    public int getTamanho() {
        return tamanhoArquivo;
    }
}

