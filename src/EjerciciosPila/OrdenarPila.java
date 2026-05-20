package EjerciciosPila;

import java.util.Stack;

public class OrdenarPila {
    public void OrdernarPila(Stack<Integer> original){
        if(original == null) throw new IllegalArgumentException("¿Te crees muy gracioso con una pila nula?");
        Stack<Integer> auxiliar = new Stack<>();
        while(!original.isEmpty()){
            int temp = original.pop();
            while(!auxiliar.isEmpty() && auxiliar.peek() > temp){
                original.push(auxiliar.pop());
            }
            auxiliar.push(temp);
        }



        for(Integer elemento : auxiliar){
            System.out.print(elemento + " ");
        }
    }

    public static void main(String[] args){
        Stack<Integer> numeros = new Stack<>();
        OrdenarPila prueba = new OrdenarPila();
        numeros.push(23);
        numeros.push(2);
        numeros.push(56);
        numeros.push(11);
        numeros.push(7);
        numeros.push(5);
        numeros.push(1);
        prueba.OrdernarPila(numeros);

    }
}
