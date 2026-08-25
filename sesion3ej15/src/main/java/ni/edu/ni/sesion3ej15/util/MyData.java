package ni.edu.ni.sesion3ej15.util;

import java.util.LinkedList;
import java.util.Queue;

public class MyData {

    private final Queue<String> documentos = new LinkedList<>();

    public void agregar(String nombre) {
        String documento = validarNombre(nombre);
        documentos.add(documento);
    }

    public String imprimir() {
        if (estaVacia()) {
            throw new IllegalStateException("No hay documentos pendientes.");
        }
        return documentos.poll();
    }

    public String mostrarSiguiente() {
        if (estaVacia()) {
            throw new IllegalStateException("No hay documentos pendientes.");
        }
        return documentos.peek();
    }

    public boolean estaVacia() {
        return documentos.isEmpty();
    }

    public int getCantidad() {
        return documentos.size();
    }

    public String listarDocumentos() {
        if (estaVacia()) {
            return "(sin documentos)";
        }
        StringBuilder texto = new StringBuilder();
        int numero = 1;
        for (String documento : documentos) {
            if (numero > 1) {
                texto.append("\n");
            }
            texto.append(numero).append(". ").append(documento);
            numero++;
        }
        return texto.toString();
    }

    private String validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingresa el nombre del documento.");
        }
        return nombre.trim();
    }
}
