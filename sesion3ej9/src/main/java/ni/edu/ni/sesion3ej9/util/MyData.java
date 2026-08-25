package ni.edu.ni.sesion3ej9.util;

import java.util.Stack;

public class MyData {

    private final Stack<Integer> pila = new Stack<>();

    public void push(int numero) {
        pila.push(numero);
    }

    public int pop() {
        if (estaVacia()) {
            throw new IllegalStateException("La pila está vacía.");
        }
        return pila.pop();
    }

    public int peek() {
        if (estaVacia()) {
            throw new IllegalStateException("La pila está vacía.");
        }
        return pila.peek();
    }

    public boolean estaVacia() {
        return pila.isEmpty();
    }

    public int getCantidad() {
        return pila.size();
    }

    public String mostrarPila() {
        if (estaVacia()) {
            return "(pila vacía)";
        }
        StringBuilder texto = new StringBuilder();
        for (int i = pila.size() - 1; i >= 0; i--) {
            texto.append(pila.get(i));
            if (i > 0) {
                texto.append("\n");
            }
        }
        return texto.toString();
    }
}
