package model;

/**
 * Representa a un proveedor externo que presta servicios a la agencia
 * (transporte, alojamiento, alimentación, entre otros).
 */
public class Proveedor extends Persona {

    private String empresa;
    private String tipoServicio;

    /**
     * Construye un proveedor con sus datos personales y comerciales.
     * @param nombre nombre del contacto del proveedor.
     * @param rut RUT validado del proveedor.
     * @param correo correo de contacto.
     * @param direccion dirección comercial.
     * @param empresa razón social de la empresa proveedora.
     * @param tipoServicio servicio que presta a la agencia.
     */
    public Proveedor(String nombre, Rut rut, String correo, Direccion direccion,
                     String empresa, String tipoServicio) {
        super(nombre, rut, correo, direccion);
        this.empresa = empresa;
        this.tipoServicio = tipoServicio;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    @Override
    public String registrar() {
        return "Proveedor asociado: " + empresa + " (" + tipoServicio + ")";
    }

    @Override
    public String mostrarDatos() {
        return "[PROVEEDOR] " + super.mostrarDatos()
                + " | Empresa: " + empresa
                + " | Servicio: " + tipoServicio;
    }
}