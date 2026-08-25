package ni.edu.ni.sesion3ej20.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Actividad {

    public static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    public static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");
    public static final DateTimeFormatter FORMATO_COMPLETO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final String titulo;
    private final LocalDate fecha;
    private final LocalTime hora;
    private LocalDateTime fechaCompletado;

    public Actividad(String titulo, LocalDate fecha, LocalTime hora) {
        this.titulo = titulo;
        this.fecha = fecha;
        this.hora = hora;
    }

    public String getTitulo() {
        return titulo;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public LocalDateTime getFechaCompletado() {
        return fechaCompletado;
    }

    public void completar(LocalDateTime momento) {
        this.fechaCompletado = momento;
    }

    public void reabrir() {
        this.fechaCompletado = null;
    }

    public String textoPendiente() {
        return hora.format(FORMATO_HORA) + "  " + titulo;
    }

    public String textoHistorial() {
        return fecha.format(FORMATO_FECHA) + " " + hora.format(FORMATO_HORA)
                + "  " + titulo
                + "  Completada: " + fechaCompletado.format(FORMATO_COMPLETO);
    }
}
