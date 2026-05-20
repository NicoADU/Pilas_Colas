package EjerciciosCola;

import java.util.LinkedList;
import java.util.Queue;

public class SimulacionTurnos {
    public void darTurno(Queue<String> urgente,Queue<String> normal){
          Queue<String> orden = new LinkedList<>();
          orden.addAll(urgente);
          orden.addAll(normal);

          for(String elemento : orden){
              System.out.println("Turno de: " + elemento);
          }
    }

    public static void main(String[] args){
        Queue<String> normal = new LinkedList<>();
        Queue<String> urgente = new LinkedList<>();
        SimulacionTurnos prueba = new SimulacionTurnos();
        urgente.offer("Nicolas Aguas");
        normal.offer("Juan Jose Restrepo");
        urgente.offer("Sofia Soto");
        urgente.offer("Sebastian Zapata");
        normal.offer("Emmanuel Ochoa");
        urgente.offer("David Alejandro Ramirez");
        normal.offer("Samuel Arango");
        prueba.darTurno(urgente,normal);
    }
}
