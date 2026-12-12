package entity;

public class Balda {

    private final int LIMITE_CELDAS = 5;

    private Celda celda1;
    private Celda celda2;
    private Celda celda3;
    private Celda celda4;
    private Celda celda5;

    /**
     *  Constructor
     */
    public Balda() {
        // TODO: 61 (HECHO) - Inicializa los atributos
        celda1 = new Celda();
        celda2 = new Celda();
        celda3 = new Celda();
        celda4 = new Celda();
        celda5 = new Celda();
    }

    public int getCantidadCeldas() {
        return LIMITE_CELDAS;
    }

    /**
     * Devuelve la referencia al atributo que se corresponde con el parámetro
     * @param numeroCelda
     * @return
     */
    public Celda getCelda(int numeroCelda) {
        // TODO: 62 (HECHO) - Devuelve la referencia al atributo que se corresponde con el parámetro (utiliza switch)
        return switch (numeroCelda) {
            case 1 -> celda1;
            case 2 -> celda2;
            case 3 -> celda3;
            case 4 -> celda4;
            case 5 -> celda5;
            default -> null;
        };
    }

    /**
     * Devuelve la cantidad de artículos que hay en la balda
     * @return
     */
    public int getCantidadArticulos() {
        // TODO: 63 (HECHO) - Contabiliza la cantidad de artículos que hay en una balda. Utiliza un bucle para acceder a
        //  cada celda con getCelda y el metodo getCantidadArticulos de celda.
        int cantidadArticulos = 0;
        for (int i = 1; i <= LIMITE_CELDAS; i++) {
            Celda celda = getCelda(i);
            cantidadArticulos += celda.getCantidadArticulos();
        }
        return cantidadArticulos;
    }

    /**
     * Devuelve la capacidad de artículos que hay en la balda
     * @return capacidad de artículos que hay en la balda
     */
    public int getCapacidadArticulos() {
        // TODO: 64 (HECHO) - Contabiliza la capacidad de artículos que hay en una balda.
        int capacidadArticulos = 0;
        for (int i = 1; i <= LIMITE_CELDAS; i++) {
            Celda celda = getCelda(i);
            capacidadArticulos += celda.getCapacidadArticulos();
        }
        return capacidadArticulos;
    }

    /**
     * Devuelve si hay sitio en alguna celda de la balda.
     * @return
     */
    public boolean haySitio() {
        // TODO: 65 (HECHO) - Devuelve si hay sitio en alguna celda de la balda.
        for (int i = 1; i <= LIMITE_CELDAS; i++) {
            Celda celda = getCelda(i);
            if (celda.haySitio()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Devuelve si hay un artículo con el id indicado en alguna celda de la balda.
     * @param id del artículo que se quiere comprobar, ej. EBOOK16
     * @return número de celda en la que se encuentra el artículo o 0 si no se encuentra, ej. 1
     */
    public int estaArticulo(String id) {
        // TODO: 66 (HECHO) - Devuelve si hay un artículo con el id indicado en alguna celda de la balda.
        for (int i = 1; i <= LIMITE_CELDAS; i++) {
            Celda celda = getCelda(i);
            if (celda.estaArticulo(id)) {
                return i;
            }
        }
        return 0;
    }

    /**
     * Inserta el artículo pasado como parámetro en la primera celda que tenga sitio.
     * @param articulo referencia al artículo que se quiere insertar
     * @return número de celda en la que se inserta o 0 si no se inserta, ej. 3
     */
    public int insertarArticulo(Articulo articulo) {
        // TODO: 67 (HECHO) - Inserta el artículo pasado como parámetro en la primera celda que tenga sitio.
        //  Devuelve el número de celda en la que se inserta o 0 si no se inserta.
        for (int i = 1; i <= LIMITE_CELDAS; i++) {
            Celda celda = getCelda(i);
            if (celda.haySitio()) {
                celda.insertarArticulo(articulo);
                return i;
            }
        }
        return 0;
    }

    /**
     * Inserta el artículo pasado como parámetro en la celda indicada.
     * @param articulo referencia al artículo que se quiere insertar
     * @param numeroCelda número de celda en la que se quiere insertar el artículo, ej. 3
     * @return true si se inserta, false si no se inserta
     */
    public boolean insertarArticulo(Articulo articulo, int numeroCelda) {
        Celda celda = getCelda(numeroCelda);
        return celda.insertarArticulo(articulo);
    }

    /**
     * Saca el artículo con el id indicado de la celda en la que se encuentre.
     * @param id del artículo que se quiere sacar, ej. EBOOK16
     * @return número de celda en la que se saca o 0 si no se saca, ej. 3
     */
    public int sacarArticulo(String id) {
        // TODO: 68 (HECHO) - Saca el artículo con el id indicado de la celda en la que se encuentre.
        //  Devuelve el número de celda en la que se saca o 0 si no se saca.
        for (int i = 1; i <= LIMITE_CELDAS; i++) {
            Celda celda = getCelda(i);
            if (celda.estaArticulo(id)) {
                celda.sacarArticulo(id);
                return i;
            }
        }
        return 0;
    }

    /**
     * Pinta la balda con el formato que se indica en los ejemplos del enunciado.
     * entity.Balda vacía:
     * ------------------------------------------------------------------
     * |            |            |            |            |            |
     * |            |            |            |            |            |
     * |            |            |            |            |            |
     * |            |            |            |            |            |
     * ------------------------------------------------------------------
     * entity.Balda llena:
     * ------------------------------------------------------------------
     * |   PROD0011 |   PROD0021 |   PROD0031 |   PROD0041 |   PROD0051 |
     * |   PROD0012 |   PROD0022 |   PROD0032 |   PROD0042 |   PROD0052 |
     * |   PROD0013 |   PROD0023 |   PROD0033 |   PROD0043 |   PROD0053 |
     * |   PROD0014 |   PROD0024 |   PROD0034 |   PROD0044 |   PROD0054 |
     * ------------------------------------------------------------------
     * entity.Balda con la celda 2 y todos los artículos 3 quitados:
     * ------------------------------------------------------------------
     * |   PROD0011 |            |   PROD0031 |   PROD0041 |   PROD0051 |
     * |   PROD0012 |            |   PROD0032 |   PROD0042 |   PROD0052 |
     * |            |            |            |            |            |
     * |   PROD0014 |            |   PROD0034 |   PROD0044 |   PROD0054 |
     * ------------------------------------------------------------------
     */
    public void pintar() {
        // TODO: 69 (HECHO) - Pinta la balda con el formato que se indica en los ejemplos del enunciado.
        System.out.println("-".repeat(1 + 13 * LIMITE_CELDAS));
        int n = getCelda(1).getCapacidadArticulos();
        for (int i = 1; i <= n; i++) {
            System.out.println("|");
            for (int j = 1; j <= LIMITE_CELDAS; j++) {
                Celda celda = getCelda(i);
                Articulo articulo = celda.getArticulo(i);
                String s = articulo != null ? articulo.getId() : " ".repeat(10);
                System.out.printf(" %10s |", s);
            }
            System.out.println();
        }
        System.out.println("-".repeat(1 + 13 * LIMITE_CELDAS));
    }

}
