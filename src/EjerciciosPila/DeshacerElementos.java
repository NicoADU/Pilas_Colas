package EjerciciosPila;

import java.util.Stack;

public class DeshacerElementos {
    public void Deshacer(String[] palabreria){
        if(palabreria == null) throw new IllegalArgumentException("No es valido");
        Stack<String> pila = new Stack<>();
        for(String palabra : palabreria){
            if(palabra.toLowerCase().equals("deshacer")){
                if(!pila.isEmpty()){
                    pila.pop();
                }
            }
            else{
                pila.push(palabra);
            }
        }

        for(String p : pila){
            System.out.println(p);
        }
    }

    public static void main(String[] args){
        DeshacerElementos prueba = new DeshacerElementos();
        String[] palabras = {"Nico","Sebas","Juanjo","David","Ochoa","Deshacer","Samu","DESHACER","Fede","DESHACER","Sofi"};
        System.out.println("Antes");
        for(int i = 0; i < palabras.length ; i++){
            System.out.println(palabras[i]);
        }
        System.out.println();
        System.out.println();
        System.out.println("Despues");
        prueba.Deshacer(palabras);
    }
}
