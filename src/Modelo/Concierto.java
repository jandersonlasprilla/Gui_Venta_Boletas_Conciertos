package Modelo;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;


public class Concierto {

    private static final Locale CO = Locale.forLanguageTag("es-CO");
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd MMM yyyy", CO);

    private final int id;
    private final String nombre;
    private final String genero;
    private final String lugar;
    private final LocalDate fecha;
    private final long precio;

    public Concierto(int id, String nombre, String genero, String lugar, LocalDate fecha, long precio) {
        this.id = id;
        this.nombre = nombre;
        this.genero = genero;
        this.lugar = lugar;
        this.fecha = fecha;
        this.precio = precio;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getGenero() { return genero; }
    public String getLugar() { return lugar; }
    public LocalDate getFecha() { return fecha; }
    public long getPrecio() { return precio; }

    public String getFechaFormateada() {
        return fecha.format(FORMATO_FECHA);
    }

   
    public static String formatearMoneda(long valor) {
        DecimalFormatSymbols simbolos = new DecimalFormatSymbols(CO);
        simbolos.setGroupingSeparator('.');
        return "$" + new DecimalFormat("#,##0", simbolos).format(valor) + " COP";
    }

   
    @Override
    public String toString() {
        return nombre + "  ·  " + getFechaFormateada();
    }
}
