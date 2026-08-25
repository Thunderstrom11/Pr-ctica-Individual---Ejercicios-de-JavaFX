package ni.edu.ni.sesion3ej7.util;

import java.util.ArrayList;

public class MyData {

    private final ArrayList<Producto> productos = new ArrayList<>();

    public void add(String nombre, int cantidad, double precio) {
        String nombreValido = validarNombre(nombre);
        validarCantidad(cantidad);
        validarPrecio(precio);

        if (buscarPorNombre(nombreValido) != -1) {
            throw new IllegalStateException("Ya existe un producto con ese nombre.");
        }

        productos.add(new Producto(nombreValido, cantidad, precio));
    }

    public int buscarPorNombre(String nombre) {
        String nombreValido = validarNombre(nombre);
        for (int i = 0; i < productos.size(); i++) {
            if (productos.get(i).getNombre().equalsIgnoreCase(nombreValido)) {
                return i;
            }
        }
        return -1;
    }

    public Producto obtenerProducto(String nombre) {
        int posicion = buscarPorNombre(nombre);
        if (posicion == -1) {
            throw new IllegalStateException("No se encontró el producto.");
        }
        return productos.get(posicion);
    }

    public void modificarCantidad(String nombre, int cantidad) {
        validarCantidad(cantidad);
        obtenerProducto(nombre).setCantidad(cantidad);
    }

    public void eliminar(String nombre) {
        int posicion = buscarPorNombre(nombre);
        if (posicion == -1) {
            throw new IllegalStateException("No se encontró el producto.");
        }
        productos.remove(posicion);
    }

    public double calcularValorTotal() {
        double total = 0;
        for (Producto producto : productos) {
            total += producto.calcularSubtotal();
        }
        return total;
    }

    public int getCantidad() {
        return productos.size();
    }

    public String listarProductos() {
        if (productos.isEmpty()) {
            return "(sin productos)";
        }
        StringBuilder texto = new StringBuilder();
        for (int i = 0; i < productos.size(); i++) {
            if (i > 0) {
                texto.append("\n");
            }
            texto.append(productos.get(i).toString());
        }
        return texto.toString();
    }

    private String validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingresa el nombre del producto.");
        }
        return nombre.trim();
    }

    private void validarCantidad(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        }
    }

    private void validarPrecio(double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
    }
}
