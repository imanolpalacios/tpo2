package tda;

/**
 * Interfaz para el TDA Grafo
 */
public interface Grafo {
    
    /**
     * Agrega un vértice al grafo
     * @param v Vértice a agregar
     * @return true si se agregó correctamente, false si ya existía
     */
    public boolean agregarVertice(int v);
    
    /**
     * Elimina un vértice del grafo
     * @param v Vértice a eliminar
     * @return true si se eliminó correctamente, false si no existía
     */
    public boolean eliminarVertice(int v);
    
    /**
     * Agrega una arista entre dos vértices con un costo específico
     * @param v1 Vértice origen
     * @param v2 Vértice destino
     * @param costo Costo de la arista
     * @return true si se agregó correctamente, false en caso contrario
     */
    public boolean agregarArista(int v1, int v2, int costo);
    
    /**
     * Elimina una arista entre dos vértices
     * @param v1 Vértice origen
     * @param v2 Vértice destino
     * @return true si se eliminó correctamente, false en caso contrario
     */
    public boolean eliminarArista(int v1, int v2);
    
    /**
     * Verifica si existe un vértice en el grafo
     * @param v Vértice a verificar
     * @return true si existe, false en caso contrario
     */
    public boolean existeVertice(int v);
    
    /**
     * Verifica si existe una arista entre dos vértices
     * @param v1 Vértice origen
     * @param v2 Vértice destino
     * @return true si existe la arista, false en caso contrario
     */
    public boolean existeArista(int v1, int v2);
    
    /**
     * Obtiene el costo de una arista entre dos vértices
     * @param v1 Vértice origen
     * @param v2 Vértice destino
     * @return El costo de la arista o -1 si no existe
     */
    public int costoArista(int v1, int v2);
    
    /**
     * Obtiene un arreglo con todos los vértices del grafo
     * @return Arreglo con los vértices del grafo
     */
    public int[] vertices();
    
    /**
     * Obtiene un arreglo con todos los adyacentes a un vértice
     * @param v Vértice del cual obtener los adyacentes
     * @return Arreglo con los vértices adyacentes
     */
    public int[] adyacentes(int v);
    
    /**
     * Obtiene la cantidad de vértices del grafo
     * @return Cantidad de vértices
     */
    public int cantidadVertices();
    
    /**
     * Obtiene la cantidad de aristas del grafo
     * @return Cantidad de aristas
     */
    public int cantidadAristas();
}
