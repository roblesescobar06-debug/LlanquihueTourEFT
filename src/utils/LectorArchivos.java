package utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import model.Cliente;
import model.Direccion;
import model.Guia;
import model.Proveedor;
import model.Rut;
import model.Tour;

/**
 * Clase utilitaria encargada de leer los archivos de texto de la carpeta datos
 * y transformar su contenido en objetos del dominio.
 * Cada archivo utiliza el punto y coma (;) como separador de campos.
 */
public class LectorArchivos {

    private static final String SEPARADOR = ";";
    private static final String RUTA_BASE = "datos/";

    /**
     * Lee el archivo de clientes y construye la lista correspondiente.
     * @return lista de clientes cargados desde el archivo.
     */
    public List<Cliente> leerClientes() {
        List<Cliente> clientes = new ArrayList<>();
        String archivo = RUTA_BASE + "clientes.txt";

        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea = lector.readLine(); // Se descarta la cabecera.

            while ((linea = lector.readLine()) != null) {
                if (linea.isBlank()) {
                    continue;
                }
                String[] campos = linea.split(SEPARADOR);

                try {
                    Rut rut = new Rut(campos[1]);
                    Direccion direccion = new Direccion(campos[3], campos[4], campos[5], campos[6]);
                    Cliente cliente = new Cliente(campos[0], rut, campos[2], direccion,
                            campos[7], campos[8]);
                    clientes.add(cliente);
                } catch (RutInvalidoException e) {
                    System.out.println("Cliente omitido por RUT inválido: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo de clientes: " + e.getMessage());
        }

        return clientes;
    }

    /**
     * Lee el archivo de guías y construye la lista correspondiente.
     * @return lista de guías cargados desde el archivo.
     */
    public List<Guia> leerGuias() {
        List<Guia> guias = new ArrayList<>();
        String archivo = RUTA_BASE + "guias.txt";

        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea = lector.readLine(); // Cabecera.

            while ((linea = lector.readLine()) != null) {
                if (linea.isBlank()) {
                    continue;
                }
                String[] campos = linea.split(SEPARADOR);

                try {
                    Rut rut = new Rut(campos[1]);
                    Direccion direccion = new Direccion(campos[3], campos[4], campos[5], campos[6]);
                    Guia guia = new Guia(campos[0], rut, campos[2], direccion,
                            campos[7], campos[8], Integer.parseInt(campos[9]));
                    guias.add(guia);
                } catch (RutInvalidoException e) {
                    System.out.println("Guía omitido por RUT inválido: " + e.getMessage());
                } catch (NumberFormatException e) {
                    System.out.println("Guía omitido: años de experiencia no numéricos.");
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo de guías: " + e.getMessage());
        }

        return guias;
    }

    /**
     * Lee el archivo de proveedores y construye la lista correspondiente.
     * @return lista de proveedores cargados desde el archivo.
     */
    public List<Proveedor> leerProveedores() {
        List<Proveedor> proveedores = new ArrayList<>();
        String archivo = RUTA_BASE + "proveedores.txt";

        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea = lector.readLine(); // Cabecera.

            while ((linea = lector.readLine()) != null) {
                if (linea.isBlank()) {
                    continue;
                }
                String[] campos = linea.split(SEPARADOR);

                try {
                    Rut rut = new Rut(campos[1]);
                    Direccion direccion = new Direccion(campos[3], campos[4], campos[5], campos[6]);
                    Proveedor proveedor = new Proveedor(campos[0], rut, campos[2], direccion,
                            campos[7], campos[8]);
                    proveedores.add(proveedor);
                } catch (RutInvalidoException e) {
                    System.out.println("Proveedor omitido por RUT inválido: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo de proveedores: " + e.getMessage());
        }

        return proveedores;
    }

    /**
     * Lee el archivo de tours y construye la lista correspondiente.
     * @return lista de tours cargados desde el archivo.
     */
    public List<Tour> leerTours() {
        List<Tour> tours = new ArrayList<>();
        String archivo = RUTA_BASE + "tours.txt";

        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea = lector.readLine(); // Cabecera.

            while ((linea = lector.readLine()) != null) {
                if (linea.isBlank()) {
                    continue;
                }
                String[] campos = linea.split(SEPARADOR);

                try {
                    Tour tour = new Tour(campos[0], campos[1], campos[2],
                            Integer.parseInt(campos[3]),
                            Double.parseDouble(campos[4]),
                            Integer.parseInt(campos[5]));
                    tours.add(tour);
                } catch (NumberFormatException e) {
                    System.out.println("Tour omitido: datos numéricos inválidos en la línea.");
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo de tours: " + e.getMessage());
        }

        return tours;
    }
}