package ni.edu.ni.sesion3ej6.util;

public class Contacto {

    private final String nombre;
    private final String telefono;
    private final String correo;

    public Contacto(String nombre, String telefono, String correo) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    @Override
    public String toString() {
        return nombre + " | " + telefono + " | " + correo;
    }
}
