//Darle una ojeadita a este
package EjerciciosPila;

import java.util.Stack;

public class EvaluarPostfija {

    public int evaluar(String expresion) {
        if (expresion == null) throw new IllegalArgumentException("¿Qué está pasando?");

        Stack<Integer> pila = new Stack<>();
        //eliminar espacios en blanco al principio-final y dividir el string en un array usando espacio como separador
        String[] tokens = expresion.trim().split(" ");

        for (String token : tokens) {
            if (token.equals("+") || token.equals("-") ||
                    token.equals("*") || token.equals("/")) {

                int b = pila.pop();
                int a = pila.pop();

                switch (token) {
                    case "+" -> pila.push(a + b);
                    case "-" -> pila.push(a - b);
                    case "*" -> pila.push(a * b);
                    case "/" -> {
                        if (b == 0) throw new ArithmeticException("Division por cero");
                        pila.push(a / b);
                    }
                }
            } else {
                pila.push(Integer.parseInt(token));
            }
        }
        return pila.pop();
    }

    public static void main(String[] args) {
        EvaluarPostfija prueba = new EvaluarPostfija();

        System.out.println(prueba.evaluar("5 3 + 2 *")); // → 16
        System.out.println(prueba.evaluar("4 2 / 3 +")); // → 5
    }
}