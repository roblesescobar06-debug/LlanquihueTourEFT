package model;

/**
 * Representa un paquete turístico ofrecido por la agencia.
 * Implementa Registrable sin heredar de Persona, ya que no es una persona.
 */
public class Tour implements Registrable {

    private String codigo;
    private String nombre;
    private String destino;
    private int duracionHoras;
    private double precio;
    private int cuposDisponibles;

    /**
     * Construye un tour con todos sus datos operativos.
     * @param codigo identificador único del tour.
     * @param nombre nombre comercial del tour.
     * @param destino lugar principal de la experiencia.
     * @param duracionHoras duración estimada en horas.
     * @param precio valor por persona en pesos.
     * @param cuposDisponibles cantidad de plazas disponibles.
     */
    public Tour(String codigo, String nombre, String destino,
                int duracionHoras, double precio, int cuposDisponibles) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.destino = destino;
        this.duracionHoras = duracionHoras;
        this.precio = precio;
        this.cuposDisponibles = cuposDisponibles;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(int duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCuposDisponibles() {
        return cuposDisponibles;
    }

    public void setCuposDisponibles(int cuposDisponibles) {
        this.cuposDisponibles = cuposDisponibles;
    }

    /**
     * Descuenta cupos del tour al confirmarse una reserva.
     * @param cantidad número de cupos a descontar.
     * @return true si había cupos suficientes y se descontaron; false en caso contrario.
     */
    public boolean descontarCupos(int cantidad) {
        if (cantidad <= 0 || cantidad > cuposDisponibles) {
            return false;
        }
        cuposDisponibles -= cantidad;
        return true;
    }

    @Override
    public String registrar() {
        return "Tour incorporado al catálogo: " + nombre + " (" + codigo + ")";
    }

    @Override
    public String mostrarDatos() {
        return "[TOUR] " + codigo + " - " + nombre
                + " | Destino: " + destino
                + " | Duración: " + duracionHoras + " h"
                + " | Precio: $" + String.format("%,.0f", precio)
                + " | Cupos: " + cuposDisponibles;
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}