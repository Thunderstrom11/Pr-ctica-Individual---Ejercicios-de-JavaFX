package ni.edu.ni.sesion3ej12.util;

import java.util.Stack;

public class MyData {

    public String invertir(String texto) {
        String valor = validarTexto(texto);
        Stack<Character> pila = new Stack<>();

        for (int i = 0; i < valor.length(); i++) {
            pila.push(valor.charAt(i));
        }

        StringBuilder invertido = new StringBuilder();
        while (!pila.isEmpty()) {
            invertido.append(pila.pop());
        }
        return invertido.toString();
    }

    private String validarTexto(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingresa una palabra o frase.");
        }
        return texto;
    }
}
