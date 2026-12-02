public class Voo {
    String data;
    String hora;
    String origem;
    String destino;
    Aeronave aeronave;
    Passageiro vetorP[];

    public Voo (String data, String hora, String origem, String destino, Aeronave aeronave) {
        this.data = data;
        this.hora = hora;
        this.origem = origem;
        this.destino = destino;
        this.aeronave = aeronave;
        this.vetorP = new Passageiro[36];
    }

    public boolean OcuparVaga (int cadeira, Passageiro passageiro) {

        if (cadeira < 0 || cadeira >= vetorP.length){
            System.out.println("Cadeira inválida");
            return false;
        }
        if(this.vetorP[cadeira] == null){
           this.vetorP[cadeira] = passageiro; 
           return true;
        } else {
            System.out.println("Cadeira " + cadeira + " já está ocupada.");
            return false;
        }
    }

    public boolean estaOcupada (int cadeira){
        if(this.vetorP[cadeira] != null){
            return true;
        } else return false;
    }

    public void imprimirVoo(){
        System.out.println("Voo de " + origem + " para " + destino + " em " + data + " às " + hora);
        System.out.println("Na aeronave: " +aeronave.getModelo());
        System.out.println("Lista de passageiros: ");
        for(int i=0; i<vetorP.length; i++){
            if (vetorP[i] == null) {
                System.out.println("Assento " + i + ": DISPONÍVEL");
            } else {
                System.out.println("Assento " + i + ": " + vetorP[i].getNome());
            }
        }
    }

}
