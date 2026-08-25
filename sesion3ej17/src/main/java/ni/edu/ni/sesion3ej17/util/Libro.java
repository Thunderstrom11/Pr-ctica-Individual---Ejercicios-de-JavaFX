package ni.edu.ni.sesion3ej17.util;

public class Libro {

    private final String titulo;
    private final String autor;
    private boolean disponible;

    public Libro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.disponible = true;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void prestar() {
        if (!disponible) {
            throw new IllegalStateException("El libro ya está prestado.");
        }
        disponible = false;
    }

    public void devolver() {
        if (disponible) {
            throw new IllegalStateException("El libro ya está disponible.");
        }
        disponible = true;
    }

    @Override
    public String toString() {
        String estado = disponible ? "disponible" : "prestado";
        return titulo + " - " + autor + " (" + estado + ")";
    }
}
