public class Palestra extends Evento{

    private String palestrante;

    public Palestra(String nome, String local, String data, String palestrante){

    super(nome, local, data);
    this.palestrante = palestrante;
    }

    @Override
    public void exibirDetalhes(){

        System.out.println("Palestrante: " +palestrante);
        System.out.println("Nome: "+getNome() );
        System.out.println("Local: " + getLocal() );
        System.out.println("Data: " + getData() );
    }

}
