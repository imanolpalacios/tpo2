package implementacion;

/**
 * Clase que representa un nodo en la lista de adyacencia
 */
public class Nodo {
    private int vertice;
    private int costo;
    private Nodo siguiente;
    
    /**
     * Constructor del nodo
     * @param vertice Vértice al que apunta este nodo
     * @param costo Costo de la arista
     */
    public Nodo(int vertice, int costo) {
        this.vertice = vertice;
        this.costo = costo;
        this.siguiente = null;
    }
    
    /**
     * Obtiene el vértice al que apunta este nodo
     * @return El vértice
     */
    public int getVertice() {
        return vertice;
    }
    
    /**
     * Establece el vértice al que apunta este nodo
     * @param vertice El vértice a establecer
     */
    public void setVertice(int vertice) {
        this.vertice = vertice;
    }
    
    /**
     * Obtiene el costo de la arista
     * @return El costo
     */
    public int getCosto() {
        return costo;
    }
    
    /**
     * Establece el costo de la arista
     * @param costo El costo a establecer
     */
    public void setCosto(int costo) {
        this.costo = costo;
    }
    
    /**
     * Obtiene el siguiente nodo en la lista
     * @return El siguiente nodo
     */
    public Nodo getSiguiente() {
        return siguiente;
    }
    
    /**
     * Establece el siguiente nodo en la lista
     * @param siguiente El nodo a establecer como siguiente
     */
    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }
}
