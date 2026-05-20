//Importar librerías
import java.util.LinkedList;
import java.util.Queue;

//Sigue principio FIFO (First In, First Out)
public class Cola {
    public static void main(String[] args){
        //Crear Cola
        Queue<String> cola = new LinkedList<>();

        //Agregar elementos
        cola.offer("Juan Jose Restrepo");
        cola.offer("Nicolas Aguas");
        cola.offer("Sebastian Zapata");
        cola.offer("David Alejandro Ramirez");
        cola.offer("Sofia Soto");

        //Ver frente (primer elemento agregado)
        System.out.println(cola.peek());

        //Eliminar primer elemento
        cola.poll();

        //verificar si está vacía
        System.out.println(cola.isEmpty());

        //Ver tamaño cola
        System.out.println(cola.size());

        //Verificar si contiene un elemento
        System.out.println(cola.contains("Sofia Soto"));

        //Imprimir sin eliminar (FIFO)
        System.out.println("Sin eliminar");
        for(String elemento : cola){
            System.out.print(elemento + " ");
        }
        System.out.println();
        //Imprimir eliminando (FIFO)
        System.out.println("Eliminando");
        while(!cola.isEmpty()){
            System.out.print(cola.poll() + " ");
        }

        //Vaciar cola
        cola.offer("Jefferson Zapata");
        cola.offer("Matias Gaviria");
        cola.offer("Santiago Valencia");
        cola.clear();


    }
}
