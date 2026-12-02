public class Curso extends Evento{

    private int duracao;

    public Curso (String nome, String local, String data, int duracao){

        super(nome, local, data);
        this.duracao = duracao;
    }
    @Override
    public void exibirDetalhes(){

        System.out.println("Nome: "+getNome() );
        System.out.println("Local: " + getLocal() );
        System.out.println("Data: " + getData() );
        System.out.println("Duração: " +duracao+ " horas");
    }
}
