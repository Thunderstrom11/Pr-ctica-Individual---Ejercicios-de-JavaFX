package ni.edu.ni.sesion3ej8.util;

import java.util.ArrayList;

public class MyData {

    private final ArrayList<String> historial = new ArrayList<>();

    public String calcular(String expresion) {
        String texto = validarExpresion(expresion);
        int posicion = buscarOperador(texto);
        char operador = texto.charAt(posicion);

        double izquierda = parsearNumero(texto.substring(0, posicion), "el número de la izquierda");
        double derecha = parsearNumero(texto.substring(posicion + 1), "el número de la derecha");
        double resultado = operar(izquierda, derecha, operador);

        String registro = formatear(izquierda) + " " + operador + " " + formatear(derecha)
                + " = " + formatear(resultado);
        historial.add(registro);
        return registro;
    }

    public String listarHistorial() {
        if (historial.isEmpty()) {
            return "(sin operaciones)";
        }
        StringBuilder texto = new StringBuilder();
        for (int i = 0; i < historial.size(); i++) {
            if (i > 0) {
                texto.append("\n");
            }
            texto.append((i + 1)).append(". ").append(historial.get(i));
        }
        return texto.toString();
    }

    public int getCantidad() {
        return historial.size();
    }

    private String validarExpresion(String expresion) {
        if (expresion == null || expresion.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingresa una operación, por ejemplo 8+2");
        }
        String texto = expresion.replace(" ", "");
        if (texto.contains("(") || texto.contains(")")) {
            throw new IllegalArgumentException("No se permiten paréntesis.");
        }
        return texto;
    }

    private int buscarOperador(String texto) {
        int posicion = -1;
        for (int i = 1; i < texto.length(); i++) {
            char caracter = texto.charAt(i);
            if (esOperador(caracter)) {
                if (posicion != -1) {
                    throw new IllegalArgumentException("Solo se permite una operación a la vez.");
                }
                posicion = i;
            }
        }
        if (posicion == -1) {
            throw new IllegalArgumentException("Usa un símbolo: +  -  *  /");
        }
        return posicion;
    }

    private boolean esOperador(char caracter) {
        return caracter == '+' || caracter == '-' || caracter == '*' || caracter == 'x'
                || caracter == 'X' || caracter == '/';
    }

    private double parsearNumero(String valor, String campo) {
        if (valor == null || valor.isEmpty()) {
            throw new IllegalArgumentException("Falta " + campo + ".");
        }
        try {
            return Double.parseDouble(valor);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Revisa " + campo + ".");
        }
    }

    private double operar(double izquierda, double derecha, char operador) {
        return switch (operador) {
            case '+' -> izquierda + derecha;
            case '-' -> izquierda - derecha;
            case '*', 'x', 'X' -> izquierda * derecha;
            case '/' -> {
                if (derecha == 0) {
                    throw new IllegalArgumentException("No se puede dividir entre cero.");
                }
                yield izquierda / derecha;
            }
            default -> throw new IllegalArgumentException("Operación no válida.");
        };
    }

    public String formatear(double valor) {
        if (valor == Math.rint(valor)) {
            return String.valueOf((long) valor);
        }
        return String.format("%.2f", valor);
    }
}
