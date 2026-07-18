package app;

import java.util.List;
import java.util.Scanner;
import java.util.Stack;

import data.GestorAgencia;
import model.Cliente;
import model.Direccion;
import model.Guia;
import model.Persona;
import model.Proveedor;
import model.Registrable;
import model.Reserva;
import model.Rut;
import model.Tour;
import utils.RutInvalidoException;

/**
 * Interfaz de usuario por consola. Presenta el menú de operaciones
 * y coordina las acciones sobre el gestor de la agencia.
 */
public class MenuConsola {

    private final GestorAgencia gestor;
    private final Scanner entrada;
    private int contadorReservas;

    /**
     * Inicializa el menú con su gestor y el lector de entrada por consola.
     */
    public MenuConsola() {
        this.gestor = new GestorAgencia();
        this.entrada = new Scanner(System.in);
        this.contadorReservas = 1;
    }

    /**
     * Inicia el sistema: carga los datos y muestra el menú hasta que el usuario salga.
     */
    public void iniciar() {
        System.out.println("Cargando datos desde archivos...");
        gestor.cargarDatosIniciales();
        System.out.println("Datos cargados correctamente.\n");

        boolean continuar = true;

        while (continuar) {
            mostrarMenu();
            String opcion = entrada.nextLine().trim();

            switch (opcion) {
                case "1" -> listarEntidadesPolimorficamente();
                case "2" -> listarTours();
                case "3" -> buscarTour();
                case "4" -> buscarPersona();
                case "5" -> filtrarToursPorPrecio();
                case "6" -> filtrarGuiasPorIdioma();
                case "7" -> registrarCliente();
                case "8" -> crearReserva();
                case "9" -> mostrarReservas();
                case "10" -> mostrarHistorial();
                case "0" -> continuar = false;
                default -> System.out.println("Opción no válida. Intente nuevamente.\n");
            }
        }

        System.out.println("Sistema finalizado. ¡Hasta pronto!");
    }

    /**
     * Muestra las opciones disponibles del sistema.
     */
    private void mostrarMenu() {
        System.out.println("==========================================");
        System.out.println("   LLANQUIHUE TOUR - SISTEMA DE GESTIÓN");
        System.out.println("==========================================");
        System.out.println("1.  Listar todas las entidades registradas");
        System.out.println("2.  Ver catálogo de tours");
        System.out.println("3.  Buscar tour por código");
        System.out.println("4.  Buscar persona por RUT");
        System.out.println("5.  Filtrar tours por precio máximo");
        System.out.println("6.  Filtrar guías por idioma");
        System.out.println("7.  Registrar nuevo cliente");
        System.out.println("8.  Crear reserva");
        System.out.println("9.  Ver reservas realizadas");
        System.out.println("10. Ver historial de operaciones");
        System.out.println("0.  Salir");
        System.out.print("Seleccione una opción: ");
    }

    /**
     * Recorre la lista polimórfica de entidades y usa instanceof
     * para mostrar información diferenciada según el tipo real de cada objeto.
     */
    private void listarEntidadesPolimorficamente() {
        System.out.println("\n--- ENTIDADES REGISTRADAS ---");
        List<Registrable> entidades = gestor.obtenerTodasLasEntidades();

        for (Registrable entidad : entidades) {
            System.out.println(entidad.mostrarDatos());

            if (entidad instanceof Cliente) {
                System.out.println("    -> Puede realizar reservas.");
            } else if (entidad instanceof Guia) {
                System.out.println("    -> Disponible para asignación a tours.");
            } else if (entidad instanceof Proveedor) {
                System.out.println("    -> Presta servicios externos a la agencia.");
            } else if (entidad instanceof Tour) {
                System.out.println("    -> Producto turístico del catálogo.");
            }
        }
        System.out.println();
    }

    /**
     * Muestra el catálogo completo de tours disponibles.
     */
    private void listarTours() {
        System.out.println("\n--- CATÁLOGO DE TOURS ---");
        for (Tour tour : gestor.getCatalogoTours().values()) {
            System.out.println(tour.mostrarDatos());
        }
        System.out.println();
    }

    /**
     * Solicita un código y busca el tour correspondiente en el HashMap.
     */
    private void buscarTour() {
        System.out.print("\nIngrese el código del tour (ej: TR001): ");
        String codigo = entrada.nextLine().trim().toUpperCase();

        Tour tour = gestor.buscarTourPorCodigo(codigo);

        if (tour != null) {
            System.out.println("Tour encontrado:");
            System.out.println(tour.mostrarDatos() + "\n");
        } else {
            System.out.println("No existe un tour con el código " + codigo + ".\n");
        }
    }

    /**
     * Solicita un RUT y busca la persona correspondiente en el sistema.
     */
    private void buscarPersona() {
        System.out.print("\nIngrese el RUT (ej: 18234567-8): ");
        String rutTexto = entrada.nextLine().trim();

        Persona persona = gestor.buscarPersonaPorRut(rutTexto);

        if (persona != null) {
            System.out.println("Persona encontrada:");
            System.out.println(persona.mostrarDatos() + "\n");
        } else {
            System.out.println("No se encontró una persona con ese RUT.\n");
        }
    }

    /**
     * Filtra y muestra los tours cuyo precio no supera un valor ingresado.
     */
    private void filtrarToursPorPrecio() {
        System.out.print("\nIngrese el precio máximo: ");

        try {
            double precioMaximo = Double.parseDouble(entrada.nextLine().trim());
            List<Tour> filtrados = gestor.filtrarToursPorPrecio(precioMaximo);

            if (filtrados.isEmpty()) {
                System.out.println("No hay tours bajo ese precio.\n");
                return;
            }

            System.out.println("Tours encontrados:");
            for (Tour tour : filtrados) {
                System.out.println(tour.mostrarDatos());
            }
            System.out.println();
        } catch (NumberFormatException e) {
            System.out.println("El precio debe ser un valor numérico.\n");
        }
    }

    /**
     * Filtra y muestra los guías que manejan un idioma determinado.
     */
    private void filtrarGuiasPorIdioma() {
        System.out.print("\nIngrese el idioma (ej: Ingles): ");
        String idioma = entrada.nextLine().trim();

        List<Guia> filtrados = gestor.filtrarGuiasPorIdioma(idioma);

        if (filtrados.isEmpty()) {
            System.out.println("No hay guías que manejen ese idioma.\n");
            return;
        }

        System.out.println("Guías encontrados:");
        for (Guia guia : filtrados) {
            System.out.println(guia.mostrarDatos());
        }
        System.out.println();
    }

    /**
     * Solicita los datos de un nuevo cliente y lo incorpora al sistema,
     * validando el RUT mediante la excepción personalizada.
     */
    private void registrarCliente() {
        System.out.println("\n--- REGISTRO DE NUEVO CLIENTE ---");

        System.out.print("Nombre completo: ");
        String nombre = entrada.nextLine().trim();

        System.out.print("RUT (formato 12345678-9): ");
        String rutTexto = entrada.nextLine().trim();

        System.out.print("Correo: ");
        String correo = entrada.nextLine().trim();

        System.out.print("Calle: ");
        String calle = entrada.nextLine().trim();

        System.out.print("Número: ");
        String numero = entrada.nextLine().trim();

        System.out.print("Comuna: ");
        String comuna = entrada.nextLine().trim();

        System.out.print("Teléfono: ");
        String telefono = entrada.nextLine().trim();

        System.out.print("Preferencia turística: ");
        String preferencia = entrada.nextLine().trim();

        try {
            Rut rut = new Rut(rutTexto);
            Direccion direccion = new Direccion(calle, numero, comuna, "Los Lagos");
            Cliente cliente = new Cliente(nombre, rut, correo, direccion, telefono, preferencia);

            gestor.agregarCliente(cliente);
            System.out.println(cliente.registrar() + "\n");
        } catch (RutInvalidoException e) {
            System.out.println("No se pudo registrar: " + e.getMessage() + "\n");
        }
    }

    /**
     * Crea una reserva vinculando un cliente, un tour y un guía existentes,
     * validando la disponibilidad de cupos.
     */
    private void crearReserva() {
        System.out.println("\n--- NUEVA RESERVA ---");

        if (gestor.getClientes().isEmpty() || gestor.getGuias().isEmpty()) {
            System.out.println("No hay clientes o guías cargados en el sistema.\n");
            return;
        }

        System.out.print("RUT del cliente: ");
        String rutCliente = entrada.nextLine().trim();
        Persona persona = gestor.buscarPersonaPorRut(rutCliente);

        if (!(persona instanceof Cliente cliente)) {
            System.out.println("No se encontró un cliente con ese RUT.\n");
            return;
        }

        System.out.print("Código del tour: ");
        String codigoTour = entrada.nextLine().trim().toUpperCase();
        Tour tour = gestor.buscarTourPorCodigo(codigoTour);

        if (tour == null) {
            System.out.println("No existe un tour con ese código.\n");
            return;
        }

        System.out.print("Cantidad de personas: ");
        int cantidad;
        try {
            cantidad = Integer.parseInt(entrada.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("La cantidad debe ser un número entero.\n");
            return;
        }

        System.out.print("Fecha del tour (dd-mm-aaaa): ");
        String fecha = entrada.nextLine().trim();

        Guia guiaAsignado = gestor.getGuias().get(0);
        String codigoReserva = "RES" + String.format("%03d", contadorReservas);

        Reserva reserva = new Reserva(codigoReserva, cliente, tour, guiaAsignado, cantidad, fecha);

        if (gestor.agregarReserva(reserva)) {
            contadorReservas++;
            System.out.println(reserva.registrar() + "\n");
        } else {
            System.out.println("No hay cupos suficientes para este tour. "
                    + "Cupos disponibles: " + tour.getCuposDisponibles() + "\n");
        }
    }

    /**
     * Muestra todas las reservas registradas en el sistema.
     */
    private void mostrarReservas() {
        System.out.println("\n--- RESERVAS REALIZADAS ---");

        if (gestor.getReservas().isEmpty()) {
            System.out.println("Aún no se han registrado reservas.\n");
            return;
        }

        for (Reserva reserva : gestor.getReservas()) {
            System.out.println(reserva.mostrarDatos());
        }
        System.out.println();
    }

    /**
     * Muestra el historial de operaciones, comenzando por la más reciente.
     */
    private void mostrarHistorial() {
        System.out.println("\n--- HISTORIAL DE OPERACIONES (más reciente primero) ---");

        Stack<String> historial = gestor.getHistorialOperaciones();

        if (historial.isEmpty()) {
            System.out.println("No hay operaciones registradas.\n");
            return;
        }

        for (int i = historial.size() - 1; i >= 0; i--) {
            System.out.println((historial.size() - i) + ". " + historial.get(i));
        }
        System.out.println();
    }
}