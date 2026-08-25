package ni.edu.ni.sesion3ej10.util;

import java.util.Stack;

public class MyData {

    private final Stack<String> operaciones = new Stack<>();

    public void guardar(String operacion) {
        String valor = validarOperacion(operacion);
        operaciones.push(valor);
    }

    public String deshacer() {
        if (estaVacia()) {
            throw new IllegalStateException("No hay operaciones para deshacer.");
        }
        return operaciones.pop();
    }

    public String obtenerActual() {
        if (estaVacia()) {
            throw new IllegalStateException("No hay operación actual.");
        }
        return operaciones.peek();
    }

    public boolean estaVacia() {
        return operaciones.isEmpty();
    }

    public int getCantidad() {
        return operaciones.size();
    }

    public String listarOperaciones() {
        if (estaVacia()) {
            return "(sin operaciones)";
        }
        StringBuilder texto = new StringBuilder();
        for (int i = 0; i < operaciones.size(); i++) {
            if (i > 0) {
                texto.append("\n");
            }
            texto.append((i + 1)).append(". ").append(operaciones.get(i));
        }
        return texto.toString();
    }

    private String validarOperacion(String operacion) {
        if (operacion == null || operacion.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingresa la operación a guardar.");
        }
        return operacion.trim();
    }
}
