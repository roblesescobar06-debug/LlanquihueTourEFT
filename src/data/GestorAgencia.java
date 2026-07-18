package data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

import model.Cliente;
import model.Guia;
import model.Persona;
import model.Proveedor;
import model.Registrable;
import model.Reserva;
import model.Tour;
import utils.LectorArchivos;

/**
 * Gestiona todas las colecciones de entidades del sistema.
 * Utiliza ArrayList para listados, HashMap para búsquedas por clave
 * y Stack para el historial de operaciones realizadas.
 */
public class GestorAgencia {

    private final List<Cliente> clientes;
    private final List<Guia> guias;
    private final List<Proveedor> proveedores;
    private final Map<String, Tour> catalogoTours;
    private final List<Reserva> reservas;
    private final Stack<String> historialOperaciones;

    private final LectorArchivos lector;

    /**
     * Inicializa todas las colecciones vacías y el lector de archivos.
     */
    public GestorAgencia() {
        this.clientes = new ArrayList<>();
        this.guias = new ArrayList<>();
        this.proveedores = new ArrayList<>();
        this.catalogoTours = new HashMap<>();
        this.reservas = new ArrayList<>();
        this.historialOperaciones = new Stack<>();
        this.lector = new LectorArchivos();
    }

    /**
     * Carga todas las entidades desde los archivos de texto de la carpeta datos.
     */
    public void cargarDatosIniciales() {
        clientes.addAll(lector.leerClientes());
        guias.addAll(lector.leerGuias());
        proveedores.addAll(lector.leerProveedores());

        for (Tour tour : lector.leerTours()) {
            catalogoTours.put(tour.getCodigo(), tour);
        }

        registrarOperacion("Carga inicial de datos completada.");
    }

    /**
     * Reúne todas las personas del sistema en una lista polimórfica.
     * @return lista de entidades que implementan Registrable.
     */
    public List<Registrable> obtenerTodasLasEntidades() {
        List<Registrable> entidades = new ArrayList<>();
        entidades.addAll(clientes);
        entidades.addAll(guias);
        entidades.addAll(proveedores);
        entidades.addAll(catalogoTours.values());
        return entidades;
    }

    /**
     * Busca un tour en el catálogo a partir de su código.
     * @param codigo identificador del tour buscado.
     * @return el tour encontrado, o null si no existe.
     */
    public Tour buscarTourPorCodigo(String codigo) {
        return catalogoTours.get(codigo);
    }

    /**
     * Busca una persona por su RUT dentro de todas las listas de personas.
     * @param rutTexto RUT en formato de texto.
     * @return la persona encontrada, o null si no existe.
     */
    public Persona buscarPersonaPorRut(String rutTexto) {
        List<Persona> todas = new ArrayList<>();
        todas.addAll(clientes);
        todas.addAll(guias);
        todas.addAll(proveedores);

        for (Persona persona : todas) {
            if (persona.getRut().toString().equalsIgnoreCase(rutTexto)) {
                return persona;
            }
        }
        return null;
    }

    /**
     * Filtra los tours cuyo precio no supera el valor indicado.
     * @param precioMaximo valor máximo aceptado.
     * @return lista de tours que cumplen la condición.
     */
    public List<Tour> filtrarToursPorPrecio(double precioMaximo) {
        List<Tour> resultado = new ArrayList<>();
        for (Tour tour : catalogoTours.values()) {
            if (tour.getPrecio() <= precioMaximo) {
                resultado.add(tour);
            }
        }
        return resultado;
    }

    /**
     * Filtra los guías que manejan un idioma determinado.
     * @param idioma idioma buscado.
     * @return lista de guías que cumplen la condición.
     */
    public List<Guia> filtrarGuiasPorIdioma(String idioma) {
        List<Guia> resultado = new ArrayList<>();
        for (Guia guia : guias) {
            if (guia.getIdioma().equalsIgnoreCase(idioma)) {
                resultado.add(guia);
            }
        }
        return resultado;
    }

    /**
     * Agrega un cliente a la colección y deja registro de la operación.
     * @param cliente cliente a incorporar.
     */
    public void agregarCliente(Cliente cliente) {
        clientes.add(cliente);
        registrarOperacion(cliente.registrar());
    }

    /**
     * Agrega una reserva y descuenta los cupos del tour asociado.
     * @param reserva reserva a registrar.
     * @return true si se pudo registrar; false si no había cupos suficientes.
     */
    public boolean agregarReserva(Reserva reserva) {
        boolean hayCupos = reserva.getTour().descontarCupos(reserva.getCantidadPersonas());

        if (!hayCupos) {
            registrarOperacion("Reserva rechazada por falta de cupos: "
                    + reserva.getTour().getNombre());
            return false;
        }

        reservas.add(reserva);
        registrarOperacion(reserva.registrar());
        return true;
    }

    /**
     * Guarda una operación en el historial (estructura tipo pila).
     * @param descripcion texto que describe la operación realizada.
     */
    public void registrarOperacion(String descripcion) {
        historialOperaciones.push(descripcion);
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    public List<Guia> getGuias() {
        return guias;
    }

    public List<Proveedor> getProveedores() {
        return proveedores;
    }

    public Map<String, Tour> getCatalogoTours() {
        return catalogoTours;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    public Stack<String> getHistorialOperaciones() {
        return historialOperaciones;
    }
}