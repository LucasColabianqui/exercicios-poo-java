public class Main {
    public static void main(String[] args) {

        Aeronave aeronave1 = new Aeronave("Santa Lucia");
        Aeronave aeronave2 = new Aeronave("Brasil");

        Passageiro passageiro1 = new Passageiro("CPF1","NOME1");
        Passageiro passageiro2 = new Passageiro("CPF2","NOME2");
        Passageiro passageiro3 = new Passageiro("CPF3","NOME3");
        Passageiro passageiro4 = new Passageiro("CPF4","NOME4");

        Voo voo1 = new Voo("12/12", "18:30", "Rio de Janeiro", "Sao Paulo", aeronave1);
        voo1.OcuparVaga(6,passageiro1);
        voo1.OcuparVaga(6,passageiro2);

        Voo voo2 = new Voo("11/11", "15:30", "Rio", "Paulo", aeronave2);
        voo2.OcuparVaga(6,passageiro3);
        voo2.OcuparVaga(7,passageiro4);

        voo1.imprimirVoo();
        System.out.println();
        voo2.imprimirVoo();
    }
}
