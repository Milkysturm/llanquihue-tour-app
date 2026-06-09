package model;

/**
 * Representa un Tour ofrecido por la agencia Llanquihue Tour.
 * <p>
 * Cada objeto Tour corresponde a una línea del archivo de datos
 * {@code tours.txt} y agrupa la información básica de una experiencia
 * turística: nombre, tipo, precio y cupos disponibles. Sus atributos son
 * privados y se acceden mediante métodos getter y setter (encapsulamiento).
 *
 * @author Olga Rivas Ahumada
 * @version 1.0
 */
public class Tour {

    /** Nombre del tour. */
    private String nombre;

    /** Tipo de tour (por ejemplo: gastronomico, lacustre, cultural). */
    private String tipo;

    /** Precio del tour expresado en pesos chilenos. */
    private int precio;

    /** Cantidad de cupos disponibles para el tour. */
    private int cupos;

    /**
     * Crea un nuevo Tour con todos sus atributos inicializados.
     *
     * @param nombre el nombre del tour
     * @param tipo   el tipo de tour (gastronomico, lacustre, cultural, etc.)
     * @param precio el precio del tour en pesos chilenos
     * @param cupos  la cantidad de cupos disponibles
     */
    public Tour(String nombre, String tipo, int precio, int cupos) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.precio = precio;
        this.cupos = cupos;
    }

    /**
     * Devuelve el nombre del tour.
     *
     * @return el nombre del tour
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del tour.
     *
     * @param nombre el nuevo nombre del tour
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Devuelve el tipo del tour.
     *
     * @return el tipo del tour
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * Establece el tipo del tour.
     *
     * @param tipo el nuevo tipo del tour
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    /**
     * Devuelve el precio del tour.
     *
     * @return el precio del tour en pesos chilenos
     */
    public int getPrecio() {
        return precio;
    }

    /**
     * Establece el precio del tour.
     *
     * @param precio el nuevo precio del tour en pesos chilenos
     */
    public void setPrecio(int precio) {
        this.precio = precio;
    }

    /**
     * Devuelve la cantidad de cupos disponibles.
     *
     * @return la cantidad de cupos disponibles
     */
    public int getCupos() {
        return cupos;
    }

    /**
     * Establece la cantidad de cupos disponibles.
     *
     * @param cupos la nueva cantidad de cupos disponibles
     */
    public void setCupos(int cupos) {
        this.cupos = cupos;
    }

    /**
     * Devuelve una representación legible del tour en formato de texto,
     * mostrando todos sus atributos.
     *
     * @return una cadena con los datos del tour
     */
    @Override
    public String toString() {
        return "Tour{" +
                "nombre='" + nombre + '\'' +
                ", tipo='" + tipo + '\'' +
                ", precio=$" + precio +
                ", cupos=" + cupos +
                '}';
    }
}