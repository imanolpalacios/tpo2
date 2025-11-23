package implementacion;

import tda.Grafo;

/**
 * Implementación del TDA Grafo utilizando listas de adyacencia
 */
public class GrafoListaAdyacencia implements Grafo {
    
    private Nodo[] listaAdyacencia;
    private int[] vertices;
    private int cantidadVertices;
    private int cantidadAristas;
    private static final int MAX_VERTICES = 100;
    
    /**
     * Constructor del grafo
     */
    public GrafoListaAdyacencia() {
        listaAdyacencia = new Nodo[MAX_VERTICES];
        vertices = new int[MAX_VERTICES];
        cantidadVertices = 0;
        cantidadAristas = 0;
    }
    
    @Override
    public boolean agregarVertice(int v) {
        // Verificamos si el vértice ya existe
        if (existeVertice(v)) {
            return false;
        }
        
        // Agregamos el vértice
        vertices[cantidadVertices] = v;
        cantidadVertices++;
        return true;
    }
    
    @Override
    public boolean eliminarVertice(int v) {
        // Buscamos el índice del vértice
        int indice = buscarIndiceVertice(v);
        
        // Si el vértice no existe, retornamos false
        if (indice == -1) {
            return false;
        }
        
        // Eliminamos todas las aristas que incluyen al vértice
        for (int i = 0; i < cantidadVertices; i++) {
            eliminarArista(vertices[i], v);
        }
        
        // Eliminamos la lista de adyacencia del vértice
        listaAdyacencia[indice] = null;
        
        // Movemos los vértices restantes para mantener el array compacto
        for (int i = indice; i < cantidadVertices - 1; i++) {
            vertices[i] = vertices[i + 1];
            listaAdyacencia[i] = listaAdyacencia[i + 1];
        }
        
        cantidadVertices--;
        return true;
    }
    
    @Override
    public boolean agregarArista(int v1, int v2, int costo) {
        // Verificamos si ambos vértices existen
        if (!existeVertice(v1) || !existeVertice(v2)) {
            return false;
        }
        
        // Verificamos si la arista ya existe
        if (existeArista(v1, v2)) {
            return false;
        }
        
        // Buscamos el índice del vértice v1
        int indice = buscarIndiceVertice(v1);
        
        // Creamos el nuevo nodo
        Nodo nuevo = new Nodo(v2, costo);
        
        // Agregamos el nodo al principio de la lista de adyacencia de v1
        nuevo.setSiguiente(listaAdyacencia[indice]);
        listaAdyacencia[indice] = nuevo;
        
        cantidadAristas++;
        return true;
    }
    
    @Override
    public boolean eliminarArista(int v1, int v2) {
        // Verificamos si ambos vértices existen
        if (!existeVertice(v1) || !existeVertice(v2)) {
            return false;
        }
        
        // Buscamos el índice del vértice v1
        int indice = buscarIndiceVertice(v1);
        
        // Verificamos si la lista de adyacencia está vacía
        if (listaAdyacencia[indice] == null) {
            return false;
        }
        
        // Caso especial: el primer nodo es el que queremos eliminar
        if (listaAdyacencia[indice].getVertice() == v2) {
            listaAdyacencia[indice] = listaAdyacencia[indice].getSiguiente();
            cantidadAristas--;
            return true;
        }
        
        // Buscamos en el resto de la lista
        Nodo actual = listaAdyacencia[indice];
        while (actual.getSiguiente() != null) {
            if (actual.getSiguiente().getVertice() == v2) {
                actual.setSiguiente(actual.getSiguiente().getSiguiente());
                cantidadAristas--;
                return true;
            }
            actual = actual.getSiguiente();
        }
        
        return false;
    }
    
    @Override
    public boolean existeVertice(int v) {
        return buscarIndiceVertice(v) != -1;
    }
    
    @Override
    public boolean existeArista(int v1, int v2) {
        // Verificamos si ambos vértices existen
        if (!existeVertice(v1) || !existeVertice(v2)) {
            return false;
        }
        
        // Buscamos el índice del vértice v1
        int indice = buscarIndiceVertice(v1);
        
        // Recorremos la lista de adyacencia de v1 buscando v2
        Nodo actual = listaAdyacencia[indice];
        while (actual != null) {
            if (actual.getVertice() == v2) {
                return true;
            }
            actual = actual.getSiguiente();
        }
        
        return false;
    }
    
    @Override
    public int costoArista(int v1, int v2) {
        // Verificamos si ambos vértices existen
        if (!existeVertice(v1) || !existeVertice(v2)) {
            return -1;
        }
        
        // Buscamos el índice del vértice v1
        int indice = buscarIndiceVertice(v1);
        
        // Recorremos la lista de adyacencia de v1 buscando v2
        Nodo actual = listaAdyacencia[indice];
        while (actual != null) {
            if (actual.getVertice() == v2) {
                return actual.getCosto();
            }
            actual = actual.getSiguiente();
        }
        
        return -1;
    }
    
    @Override
    public int[] vertices() {
        int[] resultado = new int[cantidadVertices];
        for (int i = 0; i < cantidadVertices; i++) {
            resultado[i] = vertices[i];
        }
        return resultado;
    }
    
    @Override
    public int[] adyacentes(int v) {
        // Verificamos si el vértice existe
        if (!existeVertice(v)) {
            return new int[0];
        }
        
        // Buscamos el índice del vértice
        int indice = buscarIndiceVertice(v);
        
        // Contamos los adyacentes
        int cantidadAdyacentes = 0;
        Nodo actual = listaAdyacencia[indice];
        while (actual != null) {
            cantidadAdyacentes++;
            actual = actual.getSiguiente();
        }
        
        // Creamos y llenamos el array de adyacentes
        int[] adyacentes = new int[cantidadAdyacentes];
        actual = listaAdyacencia[indice];
        for (int i = 0; i < cantidadAdyacentes; i++) {
            adyacentes[i] = actual.getVertice();
            actual = actual.getSiguiente();
        }
        
        return adyacentes;
    }
    
    @Override
    public int cantidadVertices() {
        return cantidadVertices;
    }
    
    @Override
    public int cantidadAristas() {
        return cantidadAristas;
    }
    
    /**
     * Método auxiliar para buscar el índice de un vértice en el array de vértices
     * @param v Vértice a buscar
     * @return El índice del vértice o -1 si no existe
     */
    private int buscarIndiceVertice(int v) {
        for (int i = 0; i < cantidadVertices; i++) {
            if (vertices[i] == v) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Obtiene el conjunto de vértices aislados en el grafo
     * Un vértice es aislado si no tiene aristas entrantes ni salientes
     * @return Array con los vértices aislados
     */
    public int[] verticesAislados() {
        // Contamos los vértices aislados
        int cantidadAislados = 0;
        for (int i = 0; i < cantidadVertices; i++) {
            // Un vértice está aislado si no tiene adyacentes y nadie es adyacente a él
            if (listaAdyacencia[i] == null && !tieneAristaEntrante(vertices[i])) {
                cantidadAislados++;
            }
        }
        
        // Creamos y llenamos el array de vértices aislados
        int[] aislados = new int[cantidadAislados];
        int indiceAislados = 0;
        for (int i = 0; i < cantidadVertices; i++) {
            if (listaAdyacencia[i] == null && !tieneAristaEntrante(vertices[i])) {
                aislados[indiceAislados++] = vertices[i];
            }
        }
        
        return aislados;
    }
    
    /**
     * Verifica si un vértice tiene alguna arista entrante
     * @param v Vértice a verificar
     * @return true si tiene alguna arista entrante, false en caso contrario
     */
    private boolean tieneAristaEntrante(int v) {
        for (int i = 0; i < cantidadVertices; i++) {
            if (vertices[i] != v) { // No verificamos el mismo vértice
                Nodo actual = listaAdyacencia[i];
                while (actual != null) {
                    if (actual.getVertice() == v) {
                        return true;
                    }
                    actual = actual.getSiguiente();
                }
            }
        }
        return false;
    }
    
    /**
     * Obtiene el conjunto de todos los vértices puente entre v1 y v2
     * Un vértice p es puente entre dos vértices o y d si hay una arista
     * que comienza en o y termina en p, y otra que comienza en p y termina en d
     * @param v1 Vértice origen
     * @param v2 Vértice destino
     * @return Array con los vértices puente
     */
    public int[] verticesPuente(int v1, int v2) {
        // Verificamos si ambos vértices existen
        if (!existeVertice(v1) || !existeVertice(v2)) {
            return new int[0];
        }
        
        // Contamos los vértices puente
        int cantidadPuentes = 0;
        for (int i = 0; i < cantidadVertices; i++) {
            int v = vertices[i];
            // Un vértice es puente si v1 tiene arista hacia él y él tiene arista hacia v2
            if (v != v1 && v != v2 && existeArista(v1, v) && existeArista(v, v2)) {
                cantidadPuentes++;
            }
        }
        
        // Creamos y llenamos el array de vértices puente
        int[] puentes = new int[cantidadPuentes];
        int indicePuentes = 0;
        for (int i = 0; i < cantidadVertices; i++) {
            int v = vertices[i];
            if (v != v1 && v != v2 && existeArista(v1, v) && existeArista(v, v2)) {
                puentes[indicePuentes++] = v;
            }
        }
        
        return puentes;
    }
}
