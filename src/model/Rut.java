package model;

import utils.RutInvalidoException;

/**
 * Representa un RUT chileno con su número y dígito verificador.
 * La clase valida el formato y el dígito verificador al construirse.
 */
public class Rut {

    private final int numero;
    private final char digitoVerificador;

    /**
     * Construye un RUT a partir de su representación en texto.
     * @param rutTexto RUT en formato "12345678-9" o "12.345.678-9".
     * @throws RutInvalidoException si el formato o el dígito verificador son incorrectos.
     */
    public Rut(String rutTexto) throws RutInvalidoException {
        if (rutTexto == null || rutTexto.isBlank()) {
            throw new RutInvalidoException("El RUT no puede estar vacío.");
        }

        // Se normaliza el texto: se quitan puntos y espacios, y se pasa a mayúscula.
        String limpio = rutTexto.replace(".", "").replace(" ", "").toUpperCase();

        if (!limpio.contains("-")) {
            throw new RutInvalidoException("El RUT debe incluir un guion: " + rutTexto);
        }

        String[] partes = limpio.split("-");
        if (partes.length != 2 || partes[0].isEmpty() || partes[1].isEmpty()) {
            throw new RutInvalidoException("Formato de RUT incorrecto: " + rutTexto);
        }

        try {
            this.numero = Integer.parseInt(partes[0]);
        } catch (NumberFormatException e) {
            throw new RutInvalidoException("La parte numérica del RUT no es válida: " + rutTexto);
        }

        this.digitoVerificador = partes[1].charAt(0);

        if (this.digitoVerificador != calcularDigitoVerificador(this.numero)) {
            throw new RutInvalidoException("Dígito verificador incorrecto para el RUT: " + rutTexto);
        }
    }

    /**
     * Calcula el dígito verificador de un RUT mediante el algoritmo módulo 11.
     * @param numero parte numérica del RUT.
     * @return el dígito verificador correspondiente.
     */
    private char calcularDigitoVerificador(int numero) {
        int suma = 0;
        int multiplicador = 2;

        while (numero > 0) {
            suma += (numero % 10) * multiplicador;
            numero /= 10;
            multiplicador = (multiplicador == 7) ? 2 : multiplicador + 1;
        }

        int resto = 11 - (suma % 11);

        if (resto == 11) {
            return '0';
        } else if (resto == 10) {
            return 'K';
        } else {
            return (char) (resto + '0');
        }
    }

    public int getNumero() {
        return numero;
    }

    public char getDigitoVerificador() {
        return digitoVerificador;
    }

    @Override
    public String toString() {
        return numero + "-" + digitoVerificador;
    }
}