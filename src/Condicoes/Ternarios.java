package Condicoes;

import java.util.ArrayList;
import java.util.List;

public class Ternarios {
    static void main() {

        /*
        Ternarios:variavel = (condicao) ? valorSeVerdadeiro : valorSeFalso;
         */
        short numeroDeMissoes = 11;
        String nivelDoNinja = (numeroDeMissoes >= 10) ? "Esse ninja esta com mais de 10 missoes" : "Esse ninja esta com menos de 10 missoes";
        System.out.println(nivelDoNinja);


    }
}
