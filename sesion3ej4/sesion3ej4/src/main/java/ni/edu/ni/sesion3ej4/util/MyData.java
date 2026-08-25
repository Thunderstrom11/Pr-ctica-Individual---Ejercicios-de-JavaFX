package ni.edu.ni.sesion3ej4.util;

public class MyData {

    public static final double NOTA_MINIMA = 0;
    public static final double NOTA_MAXIMA = 100;
    public static final double NOTA_APROBACION = 70;

    private final double[] notas;
    private final int capacidadMaxima;
    private int cantidad = 0;

    public MyData(int capacidadArray) throws IllegalArgumentException {
        if (capacidadArray <= 0) {
            throw new IllegalArgumentException("La cantidad de estudiantes debe ser mayor a 0.");
        }
        this.capacidadMaxima = capacidadArray;
        this.notas = new double[capacidadArray];
    }

    public void add(double nota) throws IllegalStateException, IllegalArgumentException {
        if (cantidad >= capacidadMaxima) {
            throw new IllegalStateException("Ya se registraron las " + capacidadMaxima + " notas.");
        }
        if (nota < NOTA_MINIMA || nota > NOTA_MAXIMA) {
            throw new IllegalArgumentException("La nota debe estar entre " + (int) NOTA_MINIMA + " y " + (int) NOTA_MAXIMA + ".");
        }
        notas[cantidad] = nota;
        cantidad++;
    }

    public double calcularPromedio() {
        validarDatos();
        double suma = 0;
        for (int i = 0; i < cantidad; i++) {
            suma += notas[i];
        }
        return suma / cantidad;
    }

    public double obtenerNotaMayor() {
        validarDatos();
        double mayor = notas[0];
        for (int i = 1; i < cantidad; i++) {
            if (notas[i] > mayor) {
                mayor = notas[i];
            }
        }
        return mayor;
    }

    public double obtenerNotaMenor() {
        validarDatos();
        double menor = notas[0];
        for (int i = 1; i < cantidad; i++) {
            if (notas[i] < menor) {
                menor = notas[i];
            }
        }
        return menor;
    }

    public int contarAprobados() {
        validarDatos();
        int aprobados = 0;
        for (int i = 0; i < cantidad; i++) {
            if (notas[i] >= NOTA_APROBACION) {
                aprobados++;
            }
        }
        return aprobados;
    }

    public int contarReprobados() {
        return cantidad - contarAprobados();
    }

    private void validarDatos() {
        if (cantidad == 0) {
            throw new IllegalStateException("No hay notas registradas.");
        }
    }

    public String formatearNota(double nota) {
        if (nota == Math.rint(nota)) {
            return String.valueOf((int) nota);
        }
        return String.format("%.2f", nota);
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }
}
