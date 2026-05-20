package EjerciciosCola;

import java.util.LinkedList;
import java.util.Queue;

public class AtencionCliente {
    public void atencionCliente(Queue<String> cola){
        int turno = 1;
        while(!cola.isEmpty()){
            System.out.println("Turno: " + turno++ + " Cliente: " + cola.poll());
        }
    }

    public static void main(String[] args){
        AtencionCliente atencionCliente = new AtencionCliente();
        Queue<String> prueba = new LinkedList<>();
        prueba.offer("Sebastian Zapata");
        prueba.offer("David Alejandro Ramirez");
        prueba.offer("Samuel Arango");
        prueba.offer("Juan Jose Restrepo");
        prueba.offer("Emmanuel Ochoa");
        prueba.offer("Sofia Soto");
        prueba.offer("Nicolas Aguas");
        atencionCliente.atencionCliente(prueba);
    }
}
