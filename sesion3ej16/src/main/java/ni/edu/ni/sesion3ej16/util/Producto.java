package ni.edu.ni.sesion3ej16.util;

public class Producto {

    private final String nombre;
    private final int cantidad;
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

    public double getPrecio() {
        return precio;
    }

    public double calcularSubtotal() {
        return cantidad * precio;
    }

    @Override
    public String toString() {
        return nombre + " x" + cantidad + "  C$ " + formatear(precio)
                + "  = C$ " + formatear(calcularSubtotal());
    }

    public static String formatear(double valor) {
        if (valor == Math.rint(valor)) {
            return String.valueOf((long) valor);
        }
        return String.format("%.2f", valor);
    }
}
