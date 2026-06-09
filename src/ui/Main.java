package ui;

import data.GestorDatos;
import model.Tour;

import java.util.ArrayList;

/**
 * Clase principal de la aplicación Llanquihue Tour.
 * <p>
 * Pertenece a la capa de interfaz de usuario ({@code ui}). Coordina el flujo
 * del programa: solicita la carga de los tours a {@link data.GestorDatos},
 * recorre la colección completa y aplica distintos filtros (por tipo, por
 * precio y por cupos disponibles), mostrando los resultados por consola.
 *
 * @author Olga Rivas Ahumada
 * @version 1.0
 */
public class Main {

    /**
     * Punto de entrada del programa.
     * <p>
     * Carga los tours desde el archivo de datos en un {@link ArrayList},
     * muestra el catálogo completo y luego imprime tres listados filtrados:
     * tours gastronómicos, tours económicos (precio menor o igual a 20.000)
     * y tours con amplia disponibilidad (más de 15 cupos).
     *
     * @param args argumentos de línea de comandos (no se utilizan)
     */
    public static void main(String[] args) {

        // Ruta del archivo de datos dentro de la carpeta resources
        String rutaArchivo = "src/resources/tours.txt";

        // Crea el gestor y carga los tours en un ArrayList
        GestorDatos gestor = new GestorDatos();
        ArrayList<Tour> tours = gestor.cargarTours(rutaArchivo);

        // ----- 1. RECORRIDO: mostrar todos los elementos de la colección -----
        System.out.println("=== CATALOGO COMPLETO DE TOURS ===");
        for (Tour tour : tours) {
            System.out.println(tour);
        }

        System.out.println("\nTotal de tours cargados: " + tours.size());

        // ----- 2. FILTRO POR TIPO: solo tours gastronómicos -----
        System.out.println("\n=== TOURS GASTRONOMICOS ===");
        for (Tour tour : tours) {
            if (tour.getTipo().equalsIgnoreCase("gastronomico")) {
                System.out.println(tour);
            }
        }

        // ----- 3. FILTRO POR PRECIO: tours con precio menor o igual a 20000 -----
        System.out.println("\n=== TOURS ECONOMICOS (precio <= $20.000) ===");
        for (Tour tour : tours) {
            if (tour.getPrecio() <= 20000) {
                System.out.println(tour);
            }
        }

        // ----- 4. FILTRO POR CUPOS: tours con más de 15 cupos disponibles -----
        System.out.println("\n=== TOURS CON AMPLIA DISPONIBILIDAD (mas de 15 cupos) ===");
        for (Tour tour : tours) {
            if (tour.getCupos() > 15) {
                System.out.println(tour);
            }
        }
    }
}