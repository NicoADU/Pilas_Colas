package EjerciciosPila;
import  java.util.Stack;
public class EliminarUltimo {

    public <T> void eliminar(Stack<T> pila){
        if(pila == null) throw new IllegalArgumentException("Pila nula");
        pila.pop();

        Stack<T> copia = pila;

        while(!copia.isEmpty()){
            System.out.println(copia.pop());
        }
    }

    public static void main(String[] args){
        Stack<String> nombres = new Stack<>();
        EliminarUltimo prueba = new EliminarUltimo();
        nombres.push("Sebastian Zapata");
        nombres.push("David Alejandro Ramirez");
        nombres.push("Emmanuel Ochoa");
        nombres.push("Samuel Arango");
        nombres.push("Juan Jose Restrepo");
        nombres.push("Nicolas Aguas");
        nombres.push("Sofia Soto");
        nombres.push("Federico Betancur");
        prueba.eliminar(nombres);
    }
}
