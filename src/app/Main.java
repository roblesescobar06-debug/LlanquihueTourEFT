package app;

/**
 * Punto de entrada del sistema de gestión de Llanquihue Tour.
 */
public class Main {

    /**
     * Inicia la aplicación mostrando el menú principal por consola.
     * @param args argumentos de línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        MenuConsola menu = new MenuConsola();
        menu.iniciar();
    }
}