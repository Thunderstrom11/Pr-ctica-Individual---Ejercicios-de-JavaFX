package ni.edu.ni.sesion3ej19.util;

import java.util.Stack;

public class MyData {

    private final Stack<String> deshacer = new Stack<>();
    private final Stack<String> rehacer = new Stack<>();
    private String actual = "";

    public void guardar(String texto) {
        String valor = validarTexto(texto);
        if (valor.equals(actual)) {
            throw new IllegalStateException("No hay cambios para guardar.");
        }
        deshacer.push(actual);
        actual = valor;
        rehacer.clear();
    }

    public String deshacer() {
        if (deshacer.isEmpty()) {
            throw new IllegalStateException("No hay cambios para deshacer.");
        }
        rehacer.push(actual);
        actual = deshacer.pop();
        return actual;
    }

    public String rehacer() {
        if (rehacer.isEmpty()) {
            throw new IllegalStateException("No hay cambios para rehacer.");
        }
        deshacer.push(actual);
        actual = rehacer.pop();
        return actual;
    }

    public String getActual() {
        return actual;
    }

    public boolean hayTexto() {
        return actual != null && !actual.isEmpty();
    }

    private String validarTexto(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingresa el texto a guardar.");
        }
        return texto;
    }
}
