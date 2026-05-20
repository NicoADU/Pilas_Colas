package EjerciciosPila;

import java.util.Stack;

public class VerificarBalanceSimbolos {
    public boolean verificar(String p){
       if(p == null) throw new IllegalArgumentException("Cuidadito Wazowski, estás ingresando un string nulo");
       Stack<Character> pila = new Stack<>();
        for(Character c : p.toCharArray()){
            if(c == '(' || c == '[' || c == '{'){
                pila.push(c);
            }
            else if(c == ')' || c == ']' || c == '}'){
                if(pila.isEmpty()) return false;
               char tope = pila.pop();
                if(c == ')' && tope != '(' || c == '}' && tope != '{' || c == ']' && tope != '['
                ) return false;
            }
        }

        return pila.isEmpty();
    }

    public static void main(String[] args){
        VerificarBalanceSimbolos prueba = new VerificarBalanceSimbolos();
        System.out.println(prueba.verificar("()[]{}")); // true
        System.out.println(prueba.verificar("[()]{}")); // true
        System.out.println(prueba.verificar("[(]{)}")); //false
        System.out.println(prueba.verificar("()[]{")); // false
        System.out.println(prueba.verificar("(()[]{})")); // true
    }
}
