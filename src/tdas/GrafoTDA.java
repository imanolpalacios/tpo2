package tdas;

public interface GrafoTDA<E> {
    
    /**
     * Agrega un vértice al grafo. 
     * @param v Vértice a agregar.
     */
    void agregarVertice(E v);

    /**
     * Elimina el vértice dado del grafo, junto con todas sus aristas incidentes.
     * @param v Vértice a eliminar.
     * @throws MyException Si el vértice no existe.
     */
    void eliminarVertice(E v) throws MyException;

    /**
     * Devuelve el conjunto de vértices del grafo.
     * @return Arreglo con los vértices.
     */
    E[] vertices();

    /**
     * Agrega una arista dirigida entre v1 (origen) y v2 (destino) con un peso.
     * @param v1 Vértice origen.
     * @param v2 Vértice destino.
     * @param peso Peso de la arista.
     * @throws MyException Si alguno de los vértices no existe o si la arista ya existe.
     */
    void agregarArista(E v1, E v2, int peso) throws MyException;

    /**
     * Elimina la arista dirigida entre v1 (origen) y v2 (destino).
     * @throws MyException Si la arista no existe o si alguno de los vértices no existe.
     */
    void eliminarArista(E v1, E v2) throws MyException;

    /**
     * Indica si existe una arista dirigida entre v1 y v2.
     */
    boolean existeArista(E v1, E v2) throws MyException;

    /**
     * Devuelve el peso de la arista dirigida entre v1 y v2.
     * @throws MyException Si la arista no existe o si alguno de los vértices no existe.
     */
    int pesoArista(E v1, E v2) throws MyException;

    // ----------------------------------------------------------------------
    // MÉTODOS REQUERIDOS POR EL TPO 2 (CLASE 10 - EJERCICIO 2)
    // ----------------------------------------------------------------------

    /**
     * Calcula el mayor de los costos de las aristas que SALEN del vértice v.
     * @param v Vértice de origen.
     * @return El mayor costo de arista saliente. Retorna 0 si no tiene aristas salientes.
     * @throws MyException Si el vértice v no existe.
     */
    int mayorCostoSaliente(E v) throws MyException;

    /**
     * Obtiene el conjunto de vértices Predecesores del vértice v.
     * @param v Vértice de destino.
     * @return Arreglo con las etiquetas de los predecesores.
     * @throws MyException Si el vértice v no existe.
     */
    E[] obtenerPredecesores(E v) throws MyException;
}