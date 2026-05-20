package EjerciciosCola;

import java.util.LinkedList;
import java.util.Queue;

public class FilaEstudiante {
    public void filaEstudiante(Queue<String> fila){
        System.out.println("Primero: " + fila.peek());

        String ultimo = null;
        for(String estudiante : fila){
            ultimo = estudiante;
        }

        System.out.println("Ultimo: " + ultimo);
    }

    public static void main(String[] args){
       FilaEstudiante fila = new FilaEstudiante();
       Queue<String> prueba = new LinkedList<>();
        prueba.offer("Nicolas Aguas");
        prueba.offer("Sebastian Zapata");
        prueba.offer("David Alejandro Ramirez");
        prueba.offer("Samuel Arango");
        prueba.offer("Juan Jose Restrepo");
        prueba.offer("Emmanuel Ochoa");
        prueba.offer("Sofia Soto");
        fila.filaEstudiante(prueba);
    }
}
