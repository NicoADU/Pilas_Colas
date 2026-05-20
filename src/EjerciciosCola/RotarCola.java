package EjerciciosCola;

import java.util.LinkedList;
import java.util.Queue;

public class RotarCola {
   public <T> void rotarCola(Queue<T> cola, int k){
       for(int i = 0; i < k ; i++){
           cola.offer(cola.poll());
       }

       for(T elemento : cola ){
           System.out.println(elemento);
       }
   }

   public static void main(String[] args){
       RotarCola rotar = new RotarCola();
       Queue<String> prueba = new LinkedList<>();
       prueba.offer("Nicolas Aguas");
       prueba.offer("Sebastian Zapata");
       prueba.offer("David Alejandro Ramirez");
       prueba.offer("Samuel Arango");
       prueba.offer("Juan Jose Restrepo");
       prueba.offer("Emmanuel Ochoa");
       prueba.offer("Sofia Soto");
       rotar.rotarCola(prueba,6);
   }
}
