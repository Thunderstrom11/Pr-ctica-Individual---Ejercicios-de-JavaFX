package ni.edu.ni.sesion3ej20.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class MyData {

    public static final String[] HORAS = {
            "00", "01", "02", "03", "04", "05", "06", "07",
            "08", "09", "10", "11", "12", "13", "14", "15",
            "16", "17", "18", "19", "20", "21", "22", "23"
    };

    public static final String[] MINUTOS = {"00", "15", "30", "45"};

    private final ArrayList<Actividad> pendientes = new ArrayList<>();
    private final ArrayList<Actividad> historial = new ArrayList<>();
    private final Queue<Actividad> colaDelDia = new LinkedList<>();
    private final Stack<Actividad> deshacer = new Stack<>();

    public void agregar(String titulo, LocalDate fecha, LocalTime hora) {
        String nombre = validarTexto(titulo);
        if (fecha == null) {
            throw new IllegalArgumentException("Selecciona la fecha.");
        }
        if (hora == null) {
            throw new IllegalArgumentException("Selecciona la hora.");
        }
        if (existe(nombre, fecha, hora)) {
            throw new IllegalStateException("Ya existe esa actividad en esa fecha y hora.");
        }
        pendientes.add(new Actividad(nombre, fecha, hora));
    }

    public void completar(Actividad actividad, LocalDateTime momento) {
        if (!pendientes.contains(actividad)) {
            throw new IllegalStateException("La actividad ya no está pendiente.");
        }
        actividad.completar(momento);
        pendientes.remove(actividad);
        historial.add(actividad);
        deshacer.push(actividad);
        colaDelDia.remove(actividad);
    }

    public void deshacerUltima() {
        if (deshacer.isEmpty()) {
            throw new IllegalStateException("No hay una actividad para deshacer.");
        }
        Actividad actividad = deshacer.pop();
        actividad.reabrir();
        historial.remove(actividad);
        pendientes.add(actividad);
    }

    public Actividad[] obtenerPendientesDelDia(LocalDate fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("Selecciona el día del resumen.");
        }
        ArrayList<Actividad> filtradas = new ArrayList<>();
        for (Actividad actividad : pendientes) {
            if (actividad.getFecha().equals(fecha)) {
                filtradas.add(actividad);
            }
        }
        Actividad[] arreglo = new Actividad[filtradas.size()];
        for (int i = 0; i < filtradas.size(); i++) {
            arreglo[i] = filtradas.get(i);
        }
        ordenarPorHora(arreglo);
        return arreglo;
    }

    public void prepararColaDelDia(LocalDate fecha) {
        colaDelDia.clear();
        Actividad[] delDia = obtenerPendientesDelDia(fecha);
        for (Actividad actividad : delDia) {
            colaDelDia.add(actividad);
        }
    }

    public Actividad siguienteDelDia() {
        return colaDelDia.peek();
    }

    public int getCantidadPendientes() {
        return pendientes.size();
    }

    public String listarHistorial() {
        if (historial.isEmpty()) {
            return "(sin actividades completadas)";
        }
        StringBuilder texto = new StringBuilder();
        for (int i = 0; i < historial.size(); i++) {
            if (i > 0) {
                texto.append("\n");
            }
            texto.append((i + 1)).append(". ").append(historial.get(i).textoHistorial());
        }
        return texto.toString();
    }

    private boolean existe(String titulo, LocalDate fecha, LocalTime hora) {
        for (Actividad actividad : pendientes) {
            if (actividad.getTitulo().equalsIgnoreCase(titulo)
                    && actividad.getFecha().equals(fecha)
                    && actividad.getHora().equals(hora)) {
                return true;
            }
        }
        return false;
    }

    private void ordenarPorHora(Actividad[] arreglo) {
        for (int i = 0; i < arreglo.length - 1; i++) {
            for (int j = 0; j < arreglo.length - 1 - i; j++) {
                if (arreglo[j].getHora().isAfter(arreglo[j + 1].getHora())) {
                    Actividad temporal = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temporal;
                }
            }
        }
    }

    private String validarTexto(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingresa el título de la actividad.");
        }
        return texto.trim();
    }
}
