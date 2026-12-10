package Servicio;

import Modelo.Compra;
import Modelo.Compra.MetodoPago;
import Modelo.Concierto;

import java.time.LocalDate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;


public class VentaService {

    public static final int MAX_BOLETAS_POR_CEDULA = 3;

    private final Concierto[] conciertos;
    private final Queue<Compra> historial = new ArrayDeque<>();
    private final Map<String, Integer> boletasPorCedula = new HashMap<>();
    private int consecutivo = 0;

    public VentaService() {
        this.conciertos = cargarConciertos();
    }

    private Concierto[] cargarConciertos() {
        LocalDate hoy = LocalDate.now();
        return new Concierto[] {
            new Concierto(1, "Noche de Salsa en Vivo", "Salsa", "Teatro Municipal", hoy.plusDays(15), 120_000),
            new Concierto(2, "Festival Urbano Cali", "Urbano", "Coliseo El Pueblo", hoy.plusDays(30), 150_000),
            new Concierto(3, "Rock & Pop Experience", "Rock", "Velódromo Alcides Nieto", hoy.plusDays(45), 180_000),
            new Concierto(4, "Pacífico Fusión", "Fusión", "Plaza de Toros", hoy.plusDays(60), 130_000),
            new Concierto(5, "Electro Sunset Cali", "Electrónica", "Estadio Pascual Guerrero", hoy.plusDays(75), 200_000)
        };
    }

   
    public Concierto[] getConciertos() {
        return conciertos.clone();
    }

    public int boletasCompradas(String cedula) {
        return boletasPorCedula.getOrDefault(cedula, 0);
    }

    public int boletasDisponibles(String cedula) {
        return MAX_BOLETAS_POR_CEDULA - boletasCompradas(cedula);
    }

    /**
     * 
     * @throws IllegalArgumentException 
     */
    public Compra registrarCompra(String nombre, String apellido, String cedula, Concierto concierto, int cantidad) {
        String n = normalizar(nombre);
        String a = normalizar(apellido);
        String c = cedula == null ? "" : cedula.trim();

        if (!n.matches("\\p{L}{2,30}")) {
            throw new IllegalArgumentException("Escribe solo tu primer nombre (solo letras, mínimo 2).");
        }
        if (!a.matches("\\p{L}{2,30}")) {
            throw new IllegalArgumentException("Escribe solo tu primer apellido (solo letras, mínimo 2).");
        }
        if (!c.matches("\\d{6,10}")) {
            throw new IllegalArgumentException("La cédula debe tener entre 6 y 10 dígitos.");
        }
        if (concierto == null) {
            throw new IllegalArgumentException("Selecciona un evento.");
        }
        if (cantidad < 1 || cantidad > MAX_BOLETAS_POR_CEDULA) {
            throw new IllegalArgumentException("La cantidad debe estar entre 1 y " + MAX_BOLETAS_POR_CEDULA + ".");
        }

        int yaCompradas = boletasCompradas(c);
        if (yaCompradas + cantidad > MAX_BOLETAS_POR_CEDULA) {
            int disponibles = boletasDisponibles(c);
            if (disponibles == 0) {
                throw new IllegalArgumentException("La cédula " + c + " ya alcanzó el límite de "
                        + MAX_BOLETAS_POR_CEDULA + " boletas.");
            }
            throw new IllegalArgumentException("La cédula " + c + " ya tiene " + yaCompradas
                    + " boleta(s). Solo puede comprar " + disponibles + " más.");
        }

        Compra compra = new Compra(++consecutivo, n, a, c, concierto, cantidad);
        boletasPorCedula.put(c, yaCompradas + cantidad);
        historial.offer(compra);
        return compra;
    }

    
    public void seleccionarPago(Compra compra, MetodoPago metodo) {
        if (compra == null || metodo == null) {
            throw new IllegalArgumentException("No hay una compra registrada para pagar.");
        }
        compra.setMetodoPago(metodo);
    }

    
    public List<Compra> getHistorial() {
        return new ArrayList<>(historial);
    }

    private String normalizar(String texto) {
        if (texto == null) {
            return "";
        }
        String t = texto.trim();
        if (t.isEmpty()) {
            return t;
        }
        return t.substring(0, 1).toUpperCase() + t.substring(1).toLowerCase();
    }
}
