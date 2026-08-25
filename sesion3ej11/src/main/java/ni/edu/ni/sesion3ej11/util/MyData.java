package ni.edu.ni.sesion3ej11.util;

import java.util.Stack;

public class MyData {

    public boolean estanBalanceados(String expresion) {
        String texto = validarExpresion(expresion);
        Stack<Character> pila = new Stack<>();

        for (int i = 0; i < texto.length(); i++) {
            char caracter = texto.charAt(i);
            if (caracter == '(') {
                pila.push(caracter);
            } else if (caracter == ')') {
                if (pila.isEmpty()) {
                    return false;
                }
                pila.pop();
            }
        }
        return pila.isEmpty();
    }

    public String explicar(String expresion) {
        if (estanBalanceados(expresion)) {
            return "Los paréntesis están balanceados.";
        }
        return "Los paréntesis no están balanceados.";
    }

    private String validarExpresion(String expresion) {
        if (expresion == null || expresion.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingresa una expresión matemática.");
        }
        return expresion.trim();
    }
}
