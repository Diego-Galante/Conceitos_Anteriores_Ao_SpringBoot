package Generics.naoUsando;

import java.util.ArrayList;
import java.util.List;

public class BolsaKunai {
    private List<Kunai> kunais = new ArrayList<>();

    public void adicionarKunai(Kunai kunai) {
        kunais.add(kunai);
    }

    public BolsaKunai() {
    }

    public List<Kunai> getKunais() {
        return kunais;
    }

    public void setKunais(List<Kunai> kunais) {
        this.kunais = kunais;
    }

    @Override
    public String toString() {
        return "Bolsa Kunais: " + kunais.toString();
    }
}
