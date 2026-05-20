package ColaPrioritariaSencilla;

import java.util.PriorityQueue;

public class MainAtencion {

    public static void main(String[] args){
        PriorityQueue<Paciente> orden = new PriorityQueue<>();
        orden.offer(new Paciente("Nicolas Aguas",Estado.URGENTE,1));
        orden.offer(new Paciente("Sebastian Zapata",Estado.URGENTE,2));
        orden.offer(new Paciente("Juan Jose Restrepo",Estado.NORMAL,3));
        orden.offer(new Paciente("David Alejandro Ramirez",Estado.URGENTE,4));
        orden.offer(new Paciente("Emmanuel Ochoa",Estado.NORMAL,5));
        orden.offer(new Paciente("Samuel Arango",Estado.NORMAL,6));
        orden.offer(new Paciente("Sofia Soto",Estado.URGENTE,7));

        while(!orden.isEmpty()){
            System.out.println(orden.poll());
        }
    }

}
