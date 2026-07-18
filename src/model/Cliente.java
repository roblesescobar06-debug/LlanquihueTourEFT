package model;

/**
 * Representa a un cliente de la agencia que contrata servicios turísticos.
 */
public class Cliente extends Persona {

    private String telefono;
    private String preferencia;

    /**
     * Construye un cliente con sus datos personales y comerciales.
     * @param nombre nombre completo del cliente.
     * @param rut RUT validado del cliente.
     * @param correo correo de contacto.
     * @param direccion dirección del cliente.
     * @param telefono teléfono de contacto.
     * @param preferencia tipo de experiencia turística preferida.
     */
    public Cliente(String nombre, Rut rut, String correo, Direccion direccion,
                   String telefono, String preferencia) {
        super(nombre, rut, correo, direccion);
        this.telefono = telefono;
        this.preferencia = preferencia;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getPreferencia() {
        return preferencia;
    }

    public void setPreferencia(String preferencia) {
        this.preferencia = preferencia;
    }

    @Override
    public String registrar() {
        return "Cliente registrado correctamente: " + getNombre() + " (" + getRut() + ")";
    }

    @Override
    public String mostrarDatos() {
        return "[CLIENTE] " + super.mostrarDatos()
                + " | Teléfono: " + telefono
                + " | Preferencia: " + preferencia;
    }
}