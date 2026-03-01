package Generics.usando;

import java.util.ArrayList;
import java.util.List;

public class BolsaGenerica<T> {
    //O "T" siginifica que é genérico
    //Com isso não é preciso especificar quais objetos a lista vai ter

    private List<T> equipamentos;

    public BolsaGenerica() {
        equipamentos = new ArrayList<>();
    }

    public void adicionarEquipamento(T equipamento) {
        equipamentos.add(equipamento);
    }

    public List<T> getEquipamentos() {
        return equipamentos;
    }

    public void setEquipamentos(List<T> equipamentos) {
        this.equipamentos = equipamentos;
    }

    @Override
    public String toString() {
        return "Bolsa Generica: " + equipamentos;
    }
}
