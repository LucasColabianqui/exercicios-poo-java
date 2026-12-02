import java.util.ArrayList;

public class SistemaEvento {

    private ArrayList<Evento> eventos;

    public SistemaEvento(){

       eventos = new ArrayList<>();
    }

    public void adicionarEventos(Evento e){

        eventos.add(e);
    }
    public void listarEventos(){
        for (Evento evento : eventos){
            evento.exibirDetalhes();
        }

    }
}


