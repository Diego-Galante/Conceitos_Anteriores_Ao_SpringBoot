package EstruturasDeDados.ProjetoLinkedList;

import java.util.LinkedList;

public class Main {
    static void main() {
        //Inicair Linked list com 7 ninjas
        LinkedList<Ninja> ninjas = new LinkedList<>();
        ninjas.add(new Ninja("Sasuke",18,Vilas.FOLHA));
        ninjas.add(new Ninja("Naruto",18,Vilas.FOLHA));
        ninjas.add(new Ninja("Sakura",18,Vilas.FOLHA));
        ninjas.add(new Ninja("Gaara",18,Vilas.AREIA));
        ninjas.add(new Ninja("Zabuza",30,Vilas.NEVOA));
        ninjas.add(new Ninja("Onochi",18,Vilas.PEDRA));
        ninjas.add(new Ninja("Diego",18,Vilas.NUVEM));

        //Listar os ninjas
        System.out.println(ninjas);

        //Adicionar ninja no inicio da lista
        ninjas.addFirst(new Ninja("Apollo",1,Vilas.PEDRA));
        System.out.println(ninjas);

        //Remover o ninja do inicio da fila
        ninjas.removeFirst();

        //Listar ninjas
        System.out.println(ninjas);

        //Procurar um ninja por indice
     System.out.println(ninjas.get(1));


    }
}
