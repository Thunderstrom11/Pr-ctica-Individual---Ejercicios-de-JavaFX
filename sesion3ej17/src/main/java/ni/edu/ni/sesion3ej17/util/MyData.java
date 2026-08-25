package ni.edu.ni.sesion3ej17.util;

import java.util.ArrayList;

public class MyData {

    private final ArrayList<Libro> libros = new ArrayList<>();

    public void add(String titulo, String autor) {
        String tituloValido = validarTexto(titulo, "el título");
        String autorValido = validarTexto(autor, "el autor");
        if (buscarIndice(tituloValido) != -1) {
            throw new IllegalStateException("Ya existe un libro con ese título.");
        }
        libros.add(new Libro(tituloValido, autorValido));
    }

    public Libro buscar(String titulo) {
        int posicion = buscarIndice(titulo);
        if (posicion == -1) {
            throw new IllegalStateException("No se encontró el libro.");
        }
        return libros.get(posicion);
    }

    public void prestar(String titulo) {
        buscar(titulo).prestar();
    }

    public void devolver(String titulo) {
        buscar(titulo).devolver();
    }

    public int contarDisponibles() {
        int disponibles = 0;
        for (Libro libro : libros) {
            if (libro.isDisponible()) {
                disponibles++;
            }
        }
        return disponibles;
    }

    public int getCantidad() {
        return libros.size();
    }

    public String listarLibros() {
        if (libros.isEmpty()) {
            return "(sin libros)";
        }
        StringBuilder texto = new StringBuilder();
        for (int i = 0; i < libros.size(); i++) {
            if (i > 0) {
                texto.append("\n");
            }
            texto.append((i + 1)).append(". ").append(libros.get(i));
        }
        return texto.toString();
    }

    private int buscarIndice(String titulo) {
        String tituloValido = validarTexto(titulo, "el título");
        for (int i = 0; i < libros.size(); i++) {
            if (libros.get(i).getTitulo().equalsIgnoreCase(tituloValido)) {
                return i;
            }
        }
        return -1;
    }

    private String validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingresa " + campo + ".");
        }
        return valor.trim();
    }
}
