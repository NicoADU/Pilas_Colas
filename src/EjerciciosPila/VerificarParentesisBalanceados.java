package EjerciciosPila;

import java.util.Stack;

public class VerificarParentesisBalanceados {

    public boolean verificar(String p){
        Stack<Character> contador = new Stack<>();
        for(char c : p.toCharArray()){
            if(c == '('){
                contador.push(c);
            }
            if(!contador.isEmpty() && c == ')'){
                contador.pop();
            }
        }

        return contador.isEmpty();

    }

    public static void main(String[] args){
        VerificarParentesisBalanceados prueba = new VerificarParentesisBalanceados();
        System.out.println(prueba.verificar("(())"));
        System.out.println(prueba.verificar("(())("));
        System.out.println(prueba.verificar("(()))("));
        System.out.println(prueba.verificar("(())()("));
        System.out.println(prueba.verificar("(())()"));

    }

}
