package EjerciciosPila;

import java.util.Stack;

public class InvertirPalabra {

    public void invertirPalabra(String p){
        Stack<Character> palabra = new Stack<>();
        for(int i = 0; i < p.length(); i++){
            palabra.push(p.charAt(i));
        }

        while(!palabra.isEmpty()){
            System.out.print(palabra.pop());
        }

    }

    public static void main(String[] args){
        InvertirPalabra prueba = new InvertirPalabra();
        prueba.invertirPalabra("banano");
    }


}
