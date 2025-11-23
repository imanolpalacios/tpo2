package test;

import implementacion.GrafoListaAdyacencia;

/**
 * Clase para probar la implementación del grafo con listas de adyacencia
 */
public class TestGrafoListaAdyacencia {
    
    public static void main(String[] args) {
        // Creamos un nuevo grafo
        GrafoListaAdyacencia grafo = new GrafoListaAdyacencia();
        
        System.out.println("=== Prueba de Grafo con Listas de Adyacencia ===");
        
        // Agregamos vértices
        System.out.println("\nAgregando vértices: 1, 2, 3, 4, 5, 6");
        grafo.agregarVertice(1);
        grafo.agregarVertice(2);
        grafo.agregarVertice(3);
        grafo.agregarVertice(4);
        grafo.agregarVertice(5);
        grafo.agregarVertice(6);
        
        // Mostramos los vértices del grafo
        System.out.println("\nVértices en el grafo:");
        int[] vertices = grafo.vertices();
        for (int v : vertices) {
            System.out.print(v + " ");
        }
        System.out.println("\nCantidad de vértices: " + grafo.cantidadVertices());
        
        // Agregamos aristas
        System.out.println("\nAgregando aristas:");
        System.out.println("(1 -> 2) costo 5: " + grafo.agregarArista(1, 2, 5));
        System.out.println("(1 -> 3) costo 7: " + grafo.agregarArista(1, 3, 7));
        System.out.println("(2 -> 4) costo 8: " + grafo.agregarArista(2, 4, 8));
        System.out.println("(3 -> 4) costo 3: " + grafo.agregarArista(3, 4, 3));
        System.out.println("(3 -> 5) costo 2: " + grafo.agregarArista(3, 5, 2));
        
        // Mostramos la cantidad de aristas
        System.out.println("\nCantidad de aristas: " + grafo.cantidadAristas());
        
        // Probamos existeArista y costoArista
        System.out.println("\nVerificando existencia y costo de aristas:");
        System.out.println("Existe arista (1 -> 2): " + grafo.existeArista(1, 2) + ", Costo: " + grafo.costoArista(1, 2));
        System.out.println("Existe arista (3 -> 4): " + grafo.existeArista(3, 4) + ", Costo: " + grafo.costoArista(3, 4));
        System.out.println("Existe arista (2 -> 1): " + grafo.existeArista(2, 1) + ", Costo: " + grafo.costoArista(2, 1));
        
        // Mostramos adyacentes de un vértice
        System.out.println("\nAdyacentes del vértice 1:");
        int[] adyacentes1 = grafo.adyacentes(1);
        for (int a : adyacentes1) {
            System.out.print(a + " ");
        }
        
        System.out.println("\n\nAdyacentes del vértice 3:");
        int[] adyacentes3 = grafo.adyacentes(3);
        for (int a : adyacentes3) {
            System.out.print(a + " ");
        }
        
        // Probamos vértices aislados
        System.out.println("\n\nVértices aislados:");
        int[] aislados = grafo.verticesAislados();
        if (aislados.length == 0) {
            System.out.println("No hay vértices aislados");
        } else {
            for (int a : aislados) {
                System.out.print(a + " ");
            }
        }
        
        // Agregamos un vértice aislado
        System.out.println("\n\nAgregando un vértice aislado (7)");
        grafo.agregarVertice(7);
        
        System.out.println("\nVértices aislados después de agregar 7:");
        aislados = grafo.verticesAislados();
        if (aislados.length == 0) {
            System.out.println("No hay vértices aislados");
        } else {
            for (int a : aislados) {
                System.out.print(a + " ");
            }
        }
        
        // Probamos vértices puente
        System.out.println("\n\nVértices puente entre 1 y 4:");
        int[] puentes = grafo.verticesPuente(1, 4);
        if (puentes.length == 0) {
            System.out.println("No hay vértices puente");
        } else {
            for (int p : puentes) {
                System.out.print(p + " ");
            }
        }
        
        // Eliminamos una arista y un vértice
        System.out.println("\n\nEliminando arista (1 -> 3): " + grafo.eliminarArista(1, 3));
        System.out.println("Eliminando vértice 5: " + grafo.eliminarVertice(5));
        
        // Mostramos el estado final del grafo
        System.out.println("\nEstado final del grafo:");
        System.out.println("Cantidad de vértices: " + grafo.cantidadVertices());
        System.out.println("Cantidad de aristas: " + grafo.cantidadAristas());
        
        System.out.println("\nVértices en el grafo:");
        vertices = grafo.vertices();
        for (int v : vertices) {
            System.out.print(v + " ");
        }
        
        // Volvemos a verificar vértices aislados y puentes
        System.out.println("\n\nVértices aislados final:");
        aislados = grafo.verticesAislados();
        if (aislados.length == 0) {
            System.out.println("No hay vértices aislados");
        } else {
            for (int a : aislados) {
                System.out.print(a + " ");
            }
        }
        
        System.out.println("\n\nVértices puente entre 1 y 4 final:");
        puentes = grafo.verticesPuente(1, 4);
        if (puentes.length == 0) {
            System.out.println("No hay vértices puente");
        } else {
            for (int p : puentes) {
                System.out.print(p + " ");
            }
        }
    }
}
