package ni.edu.ni.sesion3ej7.util;

public class Producto {

    private final String nombre;
    private int cantidad;
    private final double precio;

    public Producto(String nombre, int cantidad, double precio) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecio() {
        return precio;
    }

    public double calcularSubtotal() {
        return cantidad * precio;
    }

    @Override
    public String toString() {
        return nombre + " | cant: " + cantidad + " | C$ " + formatear(precio)
                + " | subtotal: C$ " + formatear(calcularSubtotal());
    }

    public static String formatear(double valor) {
        if (valor == Math.rint(valor)) {
            return String.valueOf((int) valor);
        }
        return String.format("%.2f", valor);
    }
}
