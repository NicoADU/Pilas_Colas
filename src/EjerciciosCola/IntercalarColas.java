package EjerciciosCola;

import java.util.LinkedList;
import java.util.Queue;

public class IntercalarColas {
    public <T> void intercalarCola(Queue<T> cola1, Queue<T> cola2){

        int tam = cola1.size();


        while(tam != 0 || !cola2.isEmpty()){
            if(tam != 0){
                cola1.offer(cola1.poll());
                tam--;
            }
            if(!cola2.isEmpty()){
                cola1.offer(cola2.poll());
            }
        }

        for(T elementos : cola1){
            System.out.println(elementos);
        }
    }

    public static void main(String[] args){
        Queue<Integer> uno = new LinkedList<>();
        Queue<Integer> dos = new LinkedList<>();
        IntercalarColas prueba = new IntercalarColas();
        uno.offer(1);
        uno.offer(2);
        uno.offer(3);
        uno.offer(4);
        uno.offer(5);
        dos.offer(6);
        dos.offer(7);
        dos.offer(8);
        prueba.intercalarCola(uno,dos);
    }
}
