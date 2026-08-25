package ni.edu.ni.sesion3ej14.util;

public class Turno {

    private final String codigo;
    private final String cliente;

    public Turno(String codigo, String cliente) {
        this.codigo = codigo;
        this.cliente = cliente;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getCliente() {
        return cliente;
    }

    @Override
    public String toString() {
        return codigo + " - " + cliente;
    }
}
