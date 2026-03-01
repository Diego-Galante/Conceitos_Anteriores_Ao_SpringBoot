package Generics.usando;

public class Main {
    static void main() {
        EquipamentosNinja kunai = new EquipamentosNinja("Kunai de ferro");
        EquipamentosNinja shuriken = new EquipamentosNinja("Shuriken");
        EquipamentosNinja pergaminho  = new EquipamentosNinja("Pergaminho");

        BolsaGenerica <EquipamentosNinja> bolsa = new BolsaGenerica<>();
        bolsa.adicionarEquipamento(kunai);
        bolsa.adicionarEquipamento(shuriken);
        bolsa.adicionarEquipamento(pergaminho);

        System.out.println(bolsa);
    }
}
