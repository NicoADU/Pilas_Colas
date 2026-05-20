package EjerciciosCola;

import java.util.LinkedList;
import java.util.Queue;

public class SepararNumeros {
    public void separarNumeros(Queue<Integer> numeros){
        Queue<Integer> impares = new LinkedList<>();
        int tam = numeros.size();
        for(int i = 0; i < tam ; i++ ){
            Integer e = numeros.poll();
            if(e % 2 != 0){
                impares.offer(e);
            }
            else{
                numeros.offer(e);
            }
        }

        numeros.addAll(impares);

        for(Integer elementos : numeros){
            System.out.println(elementos);
        }

    }

    public static void main(String[] args){
        SepararNumeros separar = new SepararNumeros();
        Queue<Integer> prueba = new LinkedList<>();
        prueba.offer(23);
        prueba.offer(13);
        prueba.offer(22);
        prueba.offer(44);
        prueba.offer(2);
        prueba.offer(4);
        prueba.offer(7);
        separar.separarNumeros(prueba);

    }
}
