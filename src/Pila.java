//Importar librería
import java.util.Stack;

//Sigue principio LIFO (Last In, First Out)
public class Pila {

    public static void main(String[] args){
        //Crear Pila
        Stack<String> pila = new Stack<>();

        //Agregar elementos
        pila.push("Nicolas Aguas");
        pila.push("Sebastian Zapata");
        pila.push("David Alejandro Ramirez");
        pila.push("Sofia Soto");
        pila.push("Juan Jose Restrepo");

        //Ver tope (último elemento agregado))
        System.out.println(pila.peek());

        //Eliminar último elemento
        pila.pop();

        //verificar si está vacía
        System.out.println(pila.isEmpty());

        //Ver tamaño pila
        System.out.println(pila.size());

        //Verificar si contiene elemento
        System.out.println(pila.contains("Sofia Soto"));

        //Buscar posición elemento
        System.out.println(pila.search("Nicolas Aguas"));

        //Recorrer en FIFO
        System.out.println("Recorrido FIFO");
        for(String elemento : pila){
            System.out.print(elemento + " ");
        }

        System.out.println();

        //Recorrer en LIFO (y eliminando elementos)
        System.out.println("Recorrido LIFO");
        while(!pila.isEmpty()){
            System.out.print(pila.pop() + " ");
        }

        //Vaciar pila
        pila.push("Jefferson Zapata");
        pila.push("Matias Gaviria");
        pila.push("Santiago Valencia");
        pila.clear();
    }
}
