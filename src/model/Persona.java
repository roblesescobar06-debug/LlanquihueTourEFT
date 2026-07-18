package model;

/**
 * Clase base abstracta que representa a una persona vinculada a la agencia.
 * Contiene por composición un Rut y una Direccion.
 * No se instancia directamente: se especializa en Cliente, Guia y Proveedor.
 */
public abstract class Persona implements Registrable {

    private String nombre;
    private Rut rut;
    private String correo;
    private Direccion direccion;

    /**
     * Construye una persona con sus datos básicos.
     * @param nombre nombre completo de la persona.
     * @param rut objeto Rut ya validado.
     * @param correo correo electrónico de contacto.
     * @param direccion dirección de la persona.
     */
    public Persona(String nombre, Rut rut, String correo, Direccion direccion) {
        this.nombre = nombre;
        this.rut = rut;
        this.correo = correo;
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Rut getRut() {
        return rut;
    }

    public void setRut(Rut rut) {
        this.rut = rut;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    /**
     * Entrega los datos comunes a toda persona del sistema.
     * Las subclases lo complementan con su información específica.
     * @return datos base en formato de texto.
     */
    @Override
    public String mostrarDatos() {
        return "Nombre: " + nombre
                + " | RUT: " + rut
                + " | Correo: " + correo
                + " | Dirección: " + direccion;
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}