public class Main {
    public static void main(String[] args){
        Controlador controlador = new Controlador();

        CDDEMusica cd = new CDDEMusica("Best of Rock", 29.99, "Various Artists");
        DVD dvd = new DVD("Filme de Sci-Fi", 14.99, false);

        controlador.registrarMidia(cd);
        controlador.registrarMidia(dvd);

        System.out.println("\nDetalhes das mídias registradas: ");

        controlador.listarMidias();
    }
}
