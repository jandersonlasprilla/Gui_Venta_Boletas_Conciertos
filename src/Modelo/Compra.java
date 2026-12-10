package Modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Compra {

    
    public enum MetodoPago {
        DEBITO("Tarjeta Débito"),
        CREDITO("Tarjeta Crédito");

        private final String etiqueta;

        MetodoPago(String etiqueta) { this.etiqueta = etiqueta; }

        public String getEtiqueta() { return etiqueta; }
    }

    private static final DateTimeFormatter FORMATO_REGISTRO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final int id;
    private final String nombre;
    private final String apellido;
    private final String cedula;
    private final Concierto concierto;
    private final int cantidad;
    private final long total;
    private final LocalDateTime fechaRegistro;
    private MetodoPago metodoPago; 

    public Compra(int id, String nombre, String apellido, String cedula, Concierto concierto, int cantidad) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
        this.concierto = concierto;
        this.cantidad = cantidad;
        this.total = concierto.getPrecio() * cantidad;
        this.fechaRegistro = LocalDateTime.now();
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getNombreCompleto() { return nombre + " " + apellido; }
    public String getCedula() { return cedula; }
    public Concierto getConcierto() { return concierto; }
    public int getCantidad() { return cantidad; }
    public long getTotal() { return total; }
    public MetodoPago getMetodoPago() { return metodoPago; }
    public boolean estaPagada() { return metodoPago != null; }

    public String getFechaRegistroFormateada() {
        return fechaRegistro.format(FORMATO_REGISTRO);
    }

    public void setMetodoPago(MetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }
}
