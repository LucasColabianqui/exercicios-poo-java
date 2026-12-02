public class DVD extends Midia{
    private boolean ehMusical;
    
    public DVD(String descricao, double preco, boolean ehMusical){
        super(descricao, preco);
        this.ehMusical = ehMusical;
    }
    
    @Override
    public void imprimirDetalhes() {
        System.out.println("DVD:");

        System.out.println("Descrição: "+descricao);

        System.out.println("Preço: " +preco);

        System.out.println("É musical: "+ (ehMusical ? "Sim" : "Não"));
    }
}
