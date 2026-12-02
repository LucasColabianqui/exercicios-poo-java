public abstract class Midia {
    protected String descricao;
    protected double preco;

    public Midia(String descricao, double preco) {
        this.descricao = descricao;
        this.preco = preco;
    }

    public abstract void imprimirDetalhes();
}