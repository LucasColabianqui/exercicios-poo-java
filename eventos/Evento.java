public abstract class Evento {

    private String nome;
    private String local;
    private String data;

    public Evento(String nome, String local, String data){

        this.nome = nome;
        this.local = local;
        this.data = data;
    }

    public String getNome() {
        return nome;
    }

    public String getLocal() {
        return local;
    }

    public String getData() {
        return data;
    }
    public abstract void exibirDetalhes();
}
