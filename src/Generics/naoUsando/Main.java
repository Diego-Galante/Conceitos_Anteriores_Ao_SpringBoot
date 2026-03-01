package Generics.naoUsando;

public class Main {
    static void main() {

        Kunai kunai1 = new Kunai("Kunai");
        Kunai kunai2 = new Kunai("Kunai explosiva");
        Kunai kunai3 = new Kunai("Kunai de agua");

        BolsaKunai bolsaKunai = new BolsaKunai();
        bolsaKunai.adicionarKunai(kunai1);
        bolsaKunai.adicionarKunai(kunai2);
        bolsaKunai.adicionarKunai(kunai3);
        System.out.println(bolsaKunai);
    }
}
