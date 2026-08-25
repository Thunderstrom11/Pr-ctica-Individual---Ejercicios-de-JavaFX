package ni.edu.ni.sesion3ej6.util;

import java.util.ArrayList;

public class MyData {

    private final ArrayList<Contacto> contactos = new ArrayList<>();

    public void add(String nombre, String telefono, String correo) {
        String nombreValido = validarTexto(nombre, "el nombre");
        String telefonoValido = validarTelefono(telefono);
        String correoValido = validarCorreo(correo);

        if (buscarPorNombre(nombreValido) != -1) {
            throw new IllegalStateException("Ya existe un contacto con ese nombre.");
        }

        contactos.add(new Contacto(nombreValido, telefonoValido, correoValido));
    }

    public int buscarPorNombre(String nombre) {
        String nombreValido = validarTexto(nombre, "el nombre");
        for (int i = 0; i < contactos.size(); i++) {
            if (contactos.get(i).getNombre().equalsIgnoreCase(nombreValido)) {
                return i;
            }
        }
        return -1;
    }

    public Contacto obtenerContacto(String nombre) {
        int posicion = buscarPorNombre(nombre);
        if (posicion == -1) {
            throw new IllegalStateException("No se encontró el contacto.");
        }
        return contactos.get(posicion);
    }

    public void eliminar(String nombre) {
        int posicion = buscarPorNombre(nombre);
        if (posicion == -1) {
            throw new IllegalStateException("No se encontró el contacto.");
        }
        contactos.remove(posicion);
    }

    public int getCantidad() {
        return contactos.size();
    }

    public String listarContactos() {
        if (contactos.isEmpty()) {
            return "(sin contactos)";
        }
        StringBuilder texto = new StringBuilder();
        for (int i = 0; i < contactos.size(); i++) {
            if (i > 0) {
                texto.append("\n");
            }
            texto.append(contactos.get(i).toString());
        }
        return texto.toString();
    }

    private String validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingresa " + campo + ".");
        }
        return valor.trim();
    }

    private String validarTelefono(String telefono) {
        String valor = validarTexto(telefono, "el teléfono");
        if (!valor.matches("[0-9+\\- ]{7,15}")) {
            throw new IllegalArgumentException("El teléfono debe tener entre 7 y 15 dígitos.");
        }
        return valor;
    }

    private String validarCorreo(String correo) {
        String valor = validarTexto(correo, "el correo");
        if (!valor.contains("@") || !valor.contains(".")) {
            throw new IllegalArgumentException("Ingresa un correo válido.");
        }
        return valor;
    }
}
