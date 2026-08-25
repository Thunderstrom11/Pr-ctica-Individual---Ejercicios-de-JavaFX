package ni.edu.ni.sesion3.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MisDatos {

    private final int N_de_datos = 10;
    private final int[] numeros = new int[N_de_datos];
    private int cantidad = 0;


    public void add(int numero) throws IllegalStateException {
        if (cantidad >= N_de_datos) {
            throw new IllegalStateException("Se ha alcanzado la capacidad máxima de " + N_de_datos + " elementos.");
        }
        numeros[cantidad] = numero;
        cantidad++;
    }


    private void validarContenido() throws IllegalStateException {
        if (cantidad == 0) {
            throw new IllegalStateException("No hay datos ingresados para realizar la operación.");
        }
    }

    public int getMax() {
        validarContenido();
        int mayor = numeros[0];
        for (int i = 1; i < cantidad; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
        }
        return mayor;
    }

    public int getMin() {
        validarContenido();
        int menor = numeros[0];
        for (int i = 1; i < cantidad; i++) {
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }
        return menor;
    }

    public int getSum() {
        validarContenido();
        int suma = 0;
        for (int i = 0; i < cantidad; i++) {
            suma += numeros[i];
        }
        return suma;
    }

    public double getAverage() {
        return (double) getSum() / cantidad;
    }


    public List<Integer> getPairs() {
        List<Integer> pares = new ArrayList<>();
        for (int i = 0; i < cantidad; i++) {
            if (numeros[i] % 2 == 0) {
                pares.add(numeros[i]);
            }
        }
        Collections.sort(pares);
        return pares;
    }


    public List<Integer> getOdd() {
        List<Integer> impares = new ArrayList<>();
        for (int i = 0; i < cantidad; i++) {
            if (numeros[i] % 2 != 0) {
                impares.add(numeros[i]);
            }
        }
        Collections.sort(impares);
        return impares;
    }


}