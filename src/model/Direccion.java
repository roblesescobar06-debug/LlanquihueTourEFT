package model;

/**
 * Representa la dirección física de una persona o entidad del sistema.
 * Se utiliza por composición dentro de otras clases del dominio.
 */
public class Direccion {

    private String calle;
    private String numero;
    private String comuna;
    private String region;

    /**
     * Construye una dirección completa.
     * @param calle nombre de la calle.
     * @param numero numeración del domicilio.
     * @param comuna comuna a la que pertenece.
     * @param region región del país.
     */
    public Direccion(String calle, String numero, String comuna, String region) {
        this.calle = calle;
        this.numero = numero;
        this.comuna = comuna;
        this.region = region;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getComuna() {
        return comuna;
    }

    public void setComuna(String comuna) {
        this.comuna = comuna;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    @Override
    public String toString() {
        return calle + " " + numero + ", " + comuna + ", " + region;
    }
}