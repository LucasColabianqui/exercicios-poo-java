public class CDDEMusica extends Midia{
    private String nomeArtista;

    public CDDEMusica(String descricao, double preco, String nomeArtista){
        super(descricao, preco);
        this.nomeArtista = nomeArtista;
    }

    @Override
    public void imprimirDetalhes() {
        System.out.println("Descrição: "+descricao);

        System.out.println("Preço: " +preco);

        System.out.println("Artista: "+ nomeArtista);
    }
}
