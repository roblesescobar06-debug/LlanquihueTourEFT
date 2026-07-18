package model;

/**
 * Contrato común para todas las entidades que pueden registrarse
 * y consultarse dentro del sistema de la agencia.
 */
public interface Registrable {

    /**
     * Ejecuta el registro de la entidad en el sistema.
     * @return mensaje que confirma el registro realizado.
     */
    String registrar();

    /**
     * Entrega los datos completos de la entidad en formato legible.
     * @return representación en texto de los datos de la entidad.
     */
    String mostrarDatos();
}