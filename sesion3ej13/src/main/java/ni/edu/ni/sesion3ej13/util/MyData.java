package ni.edu.ni.sesion3ej13.util;

import java.util.LinkedList;
import java.util.Queue;

public class MyData {

    private final Queue<String> clientes = new LinkedList<>();

    public void agregar(String nombre) {
        String cliente = validarNombre(nombre);
        clientes.add(cliente);
    }

    public String atender() {
        if (estaVacia()) {
            throw new IllegalStateException("No hay clientes en la cola.");
        }
        return clientes.poll();
    }

    public String mostrarSiguiente() {
        if (estaVacia()) {
            throw new IllegalStateException("No hay clientes en la cola.");
        }
        return clientes.peek();
    }

    public boolean estaVacia() {
        return clientes.isEmpty();
    }

    public int getCantidad() {
        return clientes.size();
    }

    public String listarClientes() {
        if (estaVacia()) {
            return "(sin clientes)";
        }
        StringBuilder texto = new StringBuilder();
        int numero = 1;
        for (String cliente : clientes) {
            if (numero > 1) {
                texto.append("\n");
            }
            texto.append(numero).append(". ").append(cliente);
            numero++;
        }
        return texto.toString();
    }

    private String validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingresa el nombre del cliente.");
        }
        return nombre.trim();
    }
}
