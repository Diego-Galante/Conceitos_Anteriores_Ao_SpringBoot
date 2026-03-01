package EstruturasDeDados.HashSet_E_TreeSet;

import java.util.*;

public class Main {
    static void main() {
        List<String> ninjas = new ArrayList<>();
        ninjas.add("Naruto");
        ninjas.add("Sasuke");
        ninjas.add("Sakura");
        ninjas.add("Naruto");
        ninjas.add("Boruto");
        System.out.println(ninjas);

        //HASHSET
         //Usado para ignorar elementos duplicados
        //Porem não tem ordenação
        System.out.println("------------Hashset------------");
        Set<String> ninjas2 = new HashSet<>();
        ninjas2.addAll(ninjas);//Transformei um colection em outro
        System.out.println(ninjas2);
        //ninjas2.remove(1); Não funciona com index e sim com o objeto em si
        ninjas2.remove("Sakura");

        //TreeSet
        //Coloca em ordem alfabetica e exclui duplicados
        System.out.println("--------------TreeSet--------------");
        Set<String> ninjas3 = new TreeSet<>();
        ninjas3.addAll(ninjas);
        System.out.println(ninjas3);

        //A ordem  é resultado da implementação dos objetos
        System.out.println("--------------LinkedHashSet--------------");
        Set<String> ninjas4 = new LinkedHashSet<>();
        ninjas4.addAll(ninjas);
        System.out.println(ninjas4);

    }
}
