import org.w3c.dom.ls.LSOutput;

public class Main {
    public static void main (String[]args){

        SistemaEvento sistema = new SistemaEvento();
        Curso curso1 = new Curso("curso de Biologia", "IFF - Auditorio", "15/06/25", 3);
        Palestra palestra1 = new Palestra("Motivacinal","Itaperuna - RJ", "20/11/24", "Dr mago" );

        sistema.adicionarEventos(curso1);
        sistema.adicionarEventos(palestra1);

        //Listando os eventos
        sistema.listarEventos();
    }
}
