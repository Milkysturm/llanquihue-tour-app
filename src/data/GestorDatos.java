package data;

import model.Tour;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Gestiona la lectura de datos de tours desde un archivo de texto.
 * <p>
 * Esta clase pertenece a la capa de datos del sistema. Se encarga de leer
 * el archivo {@code tours.txt} línea por línea, separar los campos de cada
 * línea y construir objetos {@link model.Tour} que se almacenan en un
 * {@link java.util.ArrayList}.
 *
 * @author Olga Rivas Ahumada
 * @version 1.0
 */
public class GestorDatos {

    /**
     * Lee un archivo de texto y construye una lista de objetos Tour.
     * <p>
     * Cada línea del archivo debe contener cuatro campos separados por
     * punto y coma ({@code ;}) en el orden: nombre, tipo, precio y cupos.
     * Las líneas vacías o con un número incorrecto de campos se omiten.
     * Si ocurre un error de lectura o de formato numérico, se informa por
     * consola y se devuelve la lista con los tours procesados hasta ese
     * momento.
     *
     * @param rutaArchivo la ruta del archivo de texto que se va a leer
     * @return un {@link ArrayList} con los objetos {@link model.Tour}
     *         creados a partir del archivo; vacío si no se pudo leer
     */
    public ArrayList<Tour> cargarTours(String rutaArchivo) {
        ArrayList<Tour> tours = new ArrayList<>();

        // try-with-resources: cierra el archivo automáticamente al terminar
        try (BufferedReader lector = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;

            // Recorre el archivo línea por línea hasta llegar al final
            while ((linea = lector.readLine()) != null) {

                // Ignora líneas vacías para evitar errores
                if (linea.trim().isEmpty()) {
                    continue;
                }

                // Separa los datos de la línea usando el punto y coma
                String[] datos = linea.split(";");

                // Valida que la línea tenga exactamente los 4 campos esperados.
                // Si no los tiene, se omite para evitar errores al crear el objeto.
                if (datos.length != 4) {
                    System.out.println("Linea ignorada por formato incorrecto: " + linea);
                    continue;
                }

                // Convierte cada campo al tipo correspondiente
                String nombre = datos[0];
                String tipo = datos[1];
                int precio = Integer.parseInt(datos[2]);
                int cupos = Integer.parseInt(datos[3]);

                // Crea el objeto Tour y lo agrega a la colección
                Tour tour = new Tour(nombre, tipo, precio, cupos);
                tours.add(tour);
            }

        } catch (IOException e) {
            // Captura errores relacionados con la lectura del archivo
            System.out.println("Error al leer el archivo: " + e.getMessage());
        } catch (NumberFormatException e) {
            // Captura errores al convertir texto a número
            System.out.println("Error en el formato de los datos numéricos: " + e.getMessage());
        }

        return tours;
    }
}
