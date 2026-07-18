package utils;

/**
 * Excepción personalizada que se lanza cuando un RUT no cumple
 * con el formato o el dígito verificador esperado.
 */
public class RutInvalidoException extends Exception {

    /**
     * Crea la excepción con un mensaje descriptivo del error.
     * @param mensaje detalle del motivo por el cual el RUT es inválido.
     */
    public RutInvalidoException(String mensaje) {
        super(mensaje);
    }
}