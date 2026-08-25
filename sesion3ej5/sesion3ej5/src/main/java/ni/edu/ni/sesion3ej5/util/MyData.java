package ni.edu.ni.sesion3ej5.util;

import java.util.ArrayList;

public class MyData {

    private final ArrayList<String> estudiantes = new ArrayList<>();

    public void add(String nombre) {
        String estudiante = validarNombre(nombre);
        estudiantes.add(estudiante);
    }

    public int buscar(String nombre) {
        String estudiante = validarNombre(nombre);
        for (int i = 0; i < estudiantes.size(); i++) {
            if (estudiantes.get(i).equalsIgnoreCase(estudiante)) {
                return i;
            }
        }
        return -1;
    }

    public boolean existe(String nombre) {
        return buscar(nombre) != -1;
    }

    public void eliminar(String nombre) {
        int posicion = buscar(nombre);
        if (posicion == -1) {
            throw new IllegalStateException("El estudiante no está en la lista.");
        }
        estudiantes.remove(posicion);
    }

    public int getCantidad() {
        return estudiantes.size();
    }

    public String listarEstudiantes() {
        if (estudiantes.isEmpty()) {
            return "(sin estudiantes)";
        }
        StringBuilder texto = new StringBuilder();
        for (int i = 0; i < estudiantes.size(); i++) {
            if (i > 0) {
                texto.append(", ");
            }
            texto.append(estudiantes.get(i));
        }
        return texto.toString();
    }

    private String validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingresa el nombre del estudiante.");
        }
        return nombre.trim();
    }
}
