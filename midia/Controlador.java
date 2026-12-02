import java.util.ArrayList;

public class Controlador {
    private ArrayList<Midia> midias = new ArrayList<>();

    public void registrarMidia(Midia m) {
        midias.add(m);
        System.out.println("Mídia resgistrada com sucesso!");
    }

    public void listarMidias() {
        for(Midia midia : midias){
            midia.imprimirDetalhes();
        }
    }
}
