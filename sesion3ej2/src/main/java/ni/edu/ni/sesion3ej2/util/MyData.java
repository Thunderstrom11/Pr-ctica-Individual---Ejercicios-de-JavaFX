package ni.edu.ni.sesion3ej2.util;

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

    public boolean getExistence(int elemento) {
        return getPosicion(elemento) != -1;
    }

    public int getPosicion(int elemento) {
        for (int i = 0; i < cantidad; i++) {
            if (numeros[i] == elemento) {
                return i;
            }
        }
        return -1;
    }

    public int getOcurrencia(int elemento) {
        int cantidadEncontrada = 0;
        for (int i = 0; i < cantidad; i++) {
            if (numeros[i] == elemento) {
                cantidadEncontrada++;
            }
        }
        return cantidadEncontrada;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }
}
