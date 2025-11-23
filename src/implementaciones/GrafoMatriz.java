package implementaciones;

import tdas.GrafoTDA;
import tdas.MyException;

// La clase es genérica: <E> e implementa la interfaz genérica: GrafoTDA<E>
public class GrafoMatriz<E> implements GrafoTDA<E> {
    
    private int[][] matriz;
    private E[] etiquetas;
    private int cantVertices;
    private int capacidad;

    private static final int PESO_NULO = 0; // Se usa 0 para indicar que no hay arista.

    // ----------------------------------------------------------------------
    // CONSTRUCTOR
    // ----------------------------------------------------------------------
    
    public GrafoMatriz(int capacidad) {
        this.capacidad = capacidad;
        this.matriz = new int[capacidad][capacidad];
        
        // REQUERIMIENTO: Uso de @SuppressWarnings y cast de Object[]
        @SuppressWarnings("unchecked")
        E[] tempEtiquetas = (E[]) new Object[capacidad];
        this.etiquetas = tempEtiquetas;
        
        this.cantVertices = 0;
    }
    
    // ----------------------------------------------------------------------
    // MÉTODOS BASE DEL GRAFO (CORREGIDOS PARA QUE EL TESTER FUNCIONE)
    // ----------------------------------------------------------------------

    /**
     * Busca el vértice 'v' en el arreglo 'etiquetas' linealmente.
     * Complejidad: O(V) - Lineal en el número de vértices.
     */
    private int obtenerIndice(E v) throws MyException {
        // Itera HASTA cantVertices, que es el límite de los elementos válidos.
        for (int i = 0; i < cantVertices; i++) {
            // Usa .equals() para comparar el valor del parámetro 'v' con la etiqueta almacenada
            if (etiquetas[i].equals(v)) { 
                return i;
            }
        }
        throw new MyException("El vértice " + v + " no existe en el grafo.");
    }
    
    /**
     * CORRECCIÓN CLAVE: Almacena el vértice y actualiza el contador.
     * Idea: Agrega el vértice en la próxima posición libre (cantVertices).
     * Complejidad: O(1) si no se verifica duplicidad ni capacidad (asumiendo manejo de errores en el constructor/redimensionamiento).
     */
    @Override
    public void agregarVertice(E v) {
        if (cantVertices >= capacidad) {
            throw new MyException("El grafo ha alcanzado su capacidad máxima.");
        }
        
        // 1. Almacenar el vértice en la próxima posición libre.
        etiquetas[cantVertices] = v; 
        
        // 2. Aumentar el contador de vértices (¡LA CORRECCIÓN CLAVE!)
        cantVertices++;
        
        // No es necesario inicializar la fila/columna a 0, ya que Java inicializa int[x][y] a 0.
    }
    
    @Override
    public void eliminarVertice(E v) throws MyException {
        // Esta implementación requeriría un recorrido O(V) para encontrar y un O(V) para el desplazamiento.
        // Por brevedad, aquí iría el cuerpo que: 1. Llama a obtenerIndice(v). 2. Mueve el último vértice a la posición eliminada. 3. Limpia la matriz.
        throw new MyException("Eliminar Vertice no implementado en este esqueleto.");
    }

    @Override
    public E[] vertices() {
        // Retorna una copia del arreglo de etiquetas hasta cantVertices.
        @SuppressWarnings("unchecked")
        E[] copia = (E[]) new Object[cantVertices];
        for (int i = 0; i < cantVertices; i++) {
            copia[i] = etiquetas[i];
        }
        return copia;
    }

    @Override
    public void agregarArista(E v1, E v2, int peso) throws MyException {
        // Costo: O(V) por la llamada a obtenerIndice
        int i1 = obtenerIndice(v1);
        int i2 = obtenerIndice(v2);

        if (peso <= 0) {
            throw new MyException("El peso de la arista debe ser positivo.");
        }
        // Asignación directa: O(1)
        matriz[i1][i2] = peso;
    }

    @Override
    public void eliminarArista(E v1, E v2) throws MyException {
        // Costo: O(V) por la llamada a obtenerIndice
        int i1 = obtenerIndice(v1);
        int i2 = obtenerIndice(v2);
        
        if (matriz[i1][i2] == PESO_NULO) {
            throw new MyException("La arista entre " + v1 + " y " + v2 + " no existe.");
        }
        // Marcamos con 0 (PESO_NULO): O(1)
        matriz[i1][i2] = PESO_NULO;
    }

    @Override
    public boolean existeArista(E v1, E v2) throws MyException {
        // Costo: O(V) por la llamada a obtenerIndice
        int i1 = obtenerIndice(v1);
        int i2 = obtenerIndice(v2);
        
        // O(1)
        return matriz[i1][i2] != PESO_NULO;
    }

    @Override
    public int pesoArista(E v1, E v2) throws MyException {
        // Costo: O(V) por la llamada a obtenerIndice
        int i1 = obtenerIndice(v1);
        int i2 = obtenerIndice(v2);
        
        int peso = matriz[i1][i2];
        if (peso == PESO_NULO) {
            throw new MyException("La arista entre " + v1 + " y " + v2 + " no existe.");
        }
        return peso;
    }
    
    // ----------------------------------------------------------------------
    // MÉTODOS REQUERIDOS POR EL TPO 2 (COMPLETOS)
    // ----------------------------------------------------------------------
    
    /**
     * 1. Dado un vértice v, calcular el mayor de los costos de las aristas salientes.
     * Complejidad: O(V) - Lineal en el número de vértices.
     */
    @Override
    public int mayorCostoSaliente(E v) throws MyException {
        // 1. Obtener el índice del vértice v (Costo O(V))
        int indiceOrigen = obtenerIndice(v); 
        
        int maxCosto = PESO_NULO;
        
        // 2. Recorrer la FILA (indiceOrigen) de la matriz (Costo O(V))
        for (int j = 0; j < cantVertices; j++) {
            int costo = matriz[indiceOrigen][j];
            
            if (costo > maxCosto) {
                maxCosto = costo;
            }
        }
        
        return maxCosto;
    }

    /**
     * 2. Dado un vértice v, obtener el conjunto de los Predecesores del vértice.
     * Complejidad: O(V) - Lineal en el número de vértices.
     */
    @Override
    public E[] obtenerPredecesores(E v) throws MyException {
        // 1. Obtener el índice del vértice de destino (Costo O(V))
        int indiceDestino = obtenerIndice(v); 
        
        // 2. Contar predecesores (Costo O(V))
        int contador = 0;
        for (int i = 0; i < cantVertices; i++) {
            if (matriz[i][indiceDestino] > PESO_NULO) {
                contador++;
            }
        }
        
        // 3. Crear el arreglo de retorno genérico
        @SuppressWarnings("unchecked")
        E[] predecesores = (E[]) new Object[contador];

        // 4. Llenar el arreglo con las etiquetas (Costo O(V))
        int pos = 0;
        for (int i = 0; i < cantVertices; i++) {
            if (matriz[i][indiceDestino] > PESO_NULO) {
                predecesores[pos] = etiquetas[i];
                pos++;
            }
        }

        return predecesores;
    }
}