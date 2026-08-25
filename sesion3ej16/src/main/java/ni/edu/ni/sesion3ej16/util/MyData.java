package ni.edu.ni.sesion3ej16.util;

import java.util.ArrayList;

public class MyData {

    public static final double IVA = 0.15;

    private final ArrayList<Producto> productos = new ArrayList<>();
    private double porcentajeDescuento = 0;

    public void add(String nombre, int cantidad, double precio) {
        String nombreValido = validarNombre(nombre);
        validarCantidad(cantidad);
        validarPrecio(precio);
        productos.add(new Producto(nombreValido, cantidad, precio));
    }

    public void aplicarDescuento(double porcentaje) {
        if (porcentaje < 0 || porcentaje > 100) {
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100.");
        }
        this.porcentajeDescuento = porcentaje;
    }

    public double calcularSubtotal() {
        validarLista();
        double subtotal = 0;
        for (Producto producto : productos) {
            subtotal += producto.calcularSubtotal();
        }
        return subtotal;
    }

    public double calcularMontoDescuento() {
        return calcularSubtotal() * (porcentajeDescuento / 100);
    }

    public double calcularBase() {
        return calcularSubtotal() - calcularMontoDescuento();
    }

    public double calcularIva() {
        return calcularBase() * IVA;
    }

    public double calcularTotal() {
        return calcularBase() + calcularIva();
    }

    public double getPorcentajeDescuento() {
        return porcentajeDescuento;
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
            texto.append((i + 1)).append(". ").append(productos.get(i));
        }
        return texto.toString();
    }

    private void validarLista() {
        if (productos.isEmpty()) {
            throw new IllegalStateException("Registra al menos un producto.");
        }
    }

    private String validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingresa el nombre del producto.");
        }
        return nombre.trim();
    }

    private void validarCantidad(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0.");
        }
    }

    private void validarPrecio(double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
    }
}
