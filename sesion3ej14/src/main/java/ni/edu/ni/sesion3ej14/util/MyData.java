package ni.edu.ni.sesion3ej14.util;

import java.util.LinkedList;
import java.util.Queue;

public class MyData {

    private final Queue<Turno> turnos = new LinkedList<>();
    private int consecutivo = 0;

    public Turno generarTurno(String nombre) {
        String cliente = validarNombre(nombre);
        consecutivo++;
        String codigo = String.format("A%03d", consecutivo);
        Turno turno = new Turno(codigo, cliente);
        turnos.add(turno);
        return turno;
    }

    public Turno llamarTurno() {
        if (estaVacia()) {
            throw new IllegalStateException("No hay clientes pendientes.");
        }
        return turnos.poll();
    }

    public Turno mostrarSiguiente() {
        if (estaVacia()) {
            throw new IllegalStateException("No hay clientes pendientes.");
        }
        return turnos.peek();
    }

    public boolean estaVacia() {
        return turnos.isEmpty();
    }

    public int getCantidad() {
        return turnos.size();
    }

    public String listarPendientes() {
        if (estaVacia()) {
            return "(sin clientes)";
        }
        StringBuilder texto = new StringBuilder();
        int numero = 1;
        for (Turno turno : turnos) {
            if (numero > 1) {
                texto.append("\n");
            }
            texto.append(numero).append(". ").append(turno);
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
