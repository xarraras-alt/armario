package entity;

public class Articulo {

    private String id;
    private String nombre;
    private double precio;

    /**
     * Constructor con parámetros
     * @param id identificador del artículo, ej. EBOOK16
     * @param nombre nombre del artículo, ej. Artículo 16
     * @param precio precio del artículo, ej. 100
     */
    public Articulo(String id, String nombre, double precio) {
        // TODO: 31 (HECHO) - Inicializa los atributos con los parámetros pasados. El id se guarda en mayúsculas.
        this.id = id.toUpperCase();
        this.nombre = nombre;
        this.precio = precio;
    }

    /**
     * Constructor sin parámetros
     */
    public Articulo() {
        // TODO: 32 (HECHO) - Inicializa los atributos utilizando this() con cadenas vacías y valores a cero.
        this("", "", 0);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id.toUpperCase();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    /**
     * Devuelve una cadena sólo con el id. ej. EBOOK16
     * @return cadena sólo con el id. ej. EBOOK16
     */
    @Override
    public String toString() {
        // TODO: 33 (HECHO) - Devuelve una cadena sólo con el id. ej. EBOOK16
        return nombre.toUpperCase() + id.toUpperCase();
    }

}
