package EstruturasDeDados.Stack_E_Queue;

import java.util.*;

public class Main {
    static void main() {

        //Array
        //estatico e tem ref de memoria
        String[] ninjasArray = new String[3];

        //Listas
        //sao dinamicas e tamanho varia
        List<String> ninjasList = new ArrayList<>();
        System.out.println("----------------Stack--------------------=-");
        //Stack
        // o ultimo adicionado é o primeiro a sair,ou seja, pensa em uma montanha de roupa
        Stack<String> ninjasStack = new Stack<>();
        //adiciona elemento
        ninjasStack.push("Naruto");
        ninjasStack.push("Sasuke");
        ninjasStack.push("Sakura");
        System.out.println("Antes pop: "+ninjasStack);
        //Retira primeiro elemento
        ninjasStack.pop();
        System.out.println("Depois pop: "+ninjasStack);
        //Mostra o proximo elemento
        System.out.println("Proximo: "+ninjasStack.peek());
        //Mostra o tamanho da pilha
        System.out.println("Tamanho da Stack: "+ninjasStack.size());
        System.out.println("-------------------Queue---------------------");
        //Queue//Filas
        //Primeiro que entra é o primeiro que sai
        Queue<String> ninjasQueue = new LinkedList<>();
        ninjasQueue.add("Naruto");//head
        ninjasQueue.add("Sasuke");
        ninjasQueue.add("Sakura");//tail
        //Mostrar fila
        System.out.println("Ninjas na fila: "+ninjasQueue);
        //Tirar o primeiro elemento
        ninjasQueue.poll();
        //Ver quem é o primeiro
        System.out.println("Ninja no head: "+ninjasQueue.peek());
        //OBS:Não dá para remover o tail



    }
}
