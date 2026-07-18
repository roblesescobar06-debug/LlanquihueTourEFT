package model;

/**
 * Representa la reserva de un tour realizada por un cliente.
 * Aplica composición: contiene un Cliente, un Tour y un Guia asignado.
 */
public class Reserva implements Registrable {

    private String codigoReserva;
    private Cliente cliente;
    private Tour tour;
    private Guia guiaAsignado;
    private int cantidadPersonas;
    private String fecha;

    /**
     * Construye una reserva vinculando cliente, tour y guía.
     * @param codigoReserva identificador único de la reserva.
     * @param cliente cliente que realiza la reserva.
     * @param tour tour reservado.
     * @param guiaAsignado guía responsable de la experiencia.
     * @param cantidadPersonas número de personas incluidas.
     * @param fecha fecha de realización del tour.
     */
    public Reserva(String codigoReserva, Cliente cliente, Tour tour,
                   Guia guiaAsignado, int cantidadPersonas, String fecha) {
        this.codigoReserva = codigoReserva;
        this.cliente = cliente;
        this.tour = tour;
        this.guiaAsignado = guiaAsignado;
        this.cantidadPersonas = cantidadPersonas;
        this.fecha = fecha;
    }

    public String getCodigoReserva() {
        return codigoReserva;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Tour getTour() {
        return tour;
    }

    public Guia getGuiaAsignado() {
        return guiaAsignado;
    }

    public void setGuiaAsignado(Guia guiaAsignado) {
        this.guiaAsignado = guiaAsignado;
    }

    public int getCantidadPersonas() {
        return cantidadPersonas;
    }

    public String getFecha() {
        return fecha;
    }

    /**
     * Calcula el valor total de la reserva.
     * @return precio del tour multiplicado por la cantidad de personas.
     */
    public double calcularTotal() {
        return tour.getPrecio() * cantidadPersonas;
    }

    @Override
    public String registrar() {
        return "Reserva confirmada: " + codigoReserva
                + " para " + cliente.getNombre()
                + " | Total: $" + String.format("%,.0f", calcularTotal());
    }

    @Override
    public String mostrarDatos() {
        return "[RESERVA] " + codigoReserva
                + " | Cliente: " + cliente.getNombre()
                + " | Tour: " + tour.getNombre()
                + " | Guía: " + guiaAsignado.getNombre()
                + " | Personas: " + cantidadPersonas
                + " | Fecha: " + fecha
                + " | Total: $" + String.format("%,.0f", calcularTotal());
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}