package model;

/**
 * Representa a un guía turístico que trabaja para la agencia.
 */
public class Guia extends Persona {

    private String idioma;
    private String especialidad;
    private int aniosExperiencia;

    /**
     * Construye un guía turístico con sus datos personales y profesionales.
     * @param nombre nombre completo del guía.
     * @param rut RUT validado del guía.
     * @param correo correo de contacto.
     * @param direccion dirección del guía.
     * @param idioma idioma en que realiza los tours.
     * @param especialidad área turística en la que se especializa.
     * @param aniosExperiencia años de experiencia acumulados.
     */
    public Guia(String nombre, Rut rut, String correo, Direccion direccion,
                String idioma, String especialidad, int aniosExperiencia) {
        super(nombre, rut, correo, direccion);
        this.idioma = idioma;
        this.especialidad = especialidad;
        this.aniosExperiencia = aniosExperiencia;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    public void setAniosExperiencia(int aniosExperiencia) {
        this.aniosExperiencia = aniosExperiencia;
    }

    @Override
    public String registrar() {
        return "Guía turístico incorporado al equipo: " + getNombre()
                + " (" + especialidad + ")";
    }

    @Override
    public String mostrarDatos() {
        return "[GUÍA] " + super.mostrarDatos()
                + " | Idioma: " + idioma
                + " | Especialidad: " + especialidad
                + " | Experiencia: " + aniosExperiencia + " años";
    }
}