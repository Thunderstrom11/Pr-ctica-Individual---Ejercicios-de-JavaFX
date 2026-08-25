package ni.edu.ni.sesion3ej3.util;

public class MyData {

    private final int[] numeros;
    private final int capacidadMaxima;
    private int cantidad = 0;

    public MyData(int capacidadArray) throws IllegalArgumentException {
        if (capacidadArray <= 0) {
            throw new IllegalArgumentException("El tamaño del arreglo debe ser mayor a 0.");
        }
        this.capacidadMaxima = capacidadArray;
        this.numeros = new int[capacidadArray];
    }

    public void add(int numero) throws IllegalStateException {
        if (cantidad >= capacidadMaxima) {
            throw new IllegalStateException("Se ha alcanzado la capacidad máxima de " + capacidadMaxima + " elementos.");
        }
        numeros[cantidad] = numero;
        cantidad++;
    }

    public int[] obtenerOriginales() {
        int[] copia = new int[cantidad];
        for (int i = 0; i < cantidad; i++) {
            copia[i] = numeros[i];
        }
        return copia;
    }

    public int[] ordenarAscendente() {
        int[] ordenados = obtenerOriginales();
        ordenarBurbuja(ordenados);
        return ordenados;
    }

    private void ordenarBurbuja(int[] arreglo) {
        for (int i = 0; i < arreglo.length - 1; i++) {
            for (int j = 0; j < arreglo.length - 1 - i; j++) {
                if (arreglo[j] > arreglo[j + 1]) {
                    intercambiar(arreglo, j, j + 1);
                }
            }
        }
    }

    private void intercambiar(int[] arreglo, int i, int j) {
        int temporal = arreglo[i];
        arreglo[i] = arreglo[j];
        arreglo[j] = temporal;
    }

    public String formatear(int[] arreglo) {
        if (arreglo == null || arreglo.length == 0) {
            return "(vacío)";
        }
        StringBuilder texto = new StringBuilder();
        for (int i = 0; i < arreglo.length; i++) {
            if (i > 0) {
                texto.append(", ");
            }
            texto.append(arreglo[i]);
        }
        return texto.toString();
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }
}
