package app;
import java.util.Scanner;
import implementaciones.GrafoMatriz;
import tdas.GrafoTDA;
import tdas.MyException;

public class TesterE10E2 {

    public static void main(String[] args) {
        // Habilitar aserciones: -ea en VM arguments de la configuración de ejecución de Eclipse
        
        System.out.println("--- Ejecutando Tester E10 - E2 (Grafo Matriz) ---");
        
        try {
            // 1. INICIALIZACIÓN Y ESTRUCTURA BÁSICA
            GrafoTDA<String> grafo = new GrafoMatriz<String>(5);
            
            System.out.println("\n-> Agregando vértices: A, B, C, D");
            grafo.agregarVertice("A");
            grafo.agregarVertice("B");
            grafo.agregarVertice("C");
            grafo.agregarVertice("D");
            
            grafo.agregarArista("A", "B", 10);
            grafo.agregarArista("A", "C", 50);
            grafo.agregarArista("B", "D", 20);
            grafo.agregarArista("C", "D", 30);
            grafo.agregarArista("D", "A", 5); 
            
            System.out.println("Grafo inicializado. Vértices: A, B, C, D");
            
            // ----------------------------------------------------------------------
            // PRUEBA 1: mayorCostoSaliente(v)
            // ----------------------------------------------------------------------
            
            System.out.println("\n--- Pruebas: Mayor Costo Saliente (O(V)) ---");

            int maxA = grafo.mayorCostoSaliente("A");
            System.out.println("Mayor costo saliente de A: " + maxA);
            assert maxA == 50 : "FALLO: Max Saliente de A debe ser 50.";

            int maxB = grafo.mayorCostoSaliente("B");
            System.out.println("Mayor costo saliente de B: " + maxB);
            assert maxB == 20 : "FALLO: Max Saliente de B debe ser 20.";

            grafo.agregarVertice("E");
            int maxE = grafo.mayorCostoSaliente("E"); 
            System.out.println("Mayor costo saliente de E (aislado): " + maxE);
            assert maxE == 0 : "FALLO: Max Saliente de E debe ser 0.";

            // ----------------------------------------------------------------------
            // PRUEBA 2: obtenerPredecesores(v) - ¡SOLUCIÓN A LA EXCEPCIÓN AQUÍ!
            // ----------------------------------------------------------------------
            
            System.out.println("\n--- Pruebas: Obtener Predecesores (O(V)) ---");

            // ANTES: String[] predD = grafo.obtenerPredecesores("D"); <--- CAUSABA EL ERROR
            // AHORA: Lo recibimos como Object[] para evitar el ClassCastException
            Object[] predD = grafo.obtenerPredecesores("D"); 
            System.out.print("Predecesores de D: ");
            // Iteramos sobre Object[], Java usará toString() implícitamente
            for (Object p : predD) { System.out.print(p + " "); }
            System.out.println();
            assert predD.length == 2 : "FALLO: D debe tener 2 predecesores.";

            Object[] predB = grafo.obtenerPredecesores("B");
            System.out.print("Predecesores de B: ");
            for (Object p : predB) { System.out.print(p + " "); }
            System.out.println();
            assert predB.length == 1 : "FALLO: B debe tener 1 predecesor.";

            Object[] predE = grafo.obtenerPredecesores("E");
            System.out.print("Predecesores de E: ");
            for (Object p : predE) { System.out.print(p + " "); }
            System.out.println();
            assert predE.length == 0 : "FALLO: E debe tener 0 predecesores.";

            // ----------------------------------------------------------------------
            // PRUEBA 3: Casos Borde (Excepciones)
            // ----------------------------------------------------------------------

            System.out.println("\n--- Pruebas: Casos Borde (Excepciones) ---");
            boolean excepcionLanzada = false;
            try {
                grafo.mayorCostoSaliente("X"); 
            } catch (MyException e) {
                excepcionLanzada = true;
                System.out.println("Excepción esperada: " + e.getMessage());
            }
            assert excepcionLanzada : "FALLO: Debe lanzar MyException para vértice inexistente.";


            System.out.println("\n✅ Todos los tests del Grafo Matriz pasaron exitosamente (incluyendo aserciones)!");

        } catch (MyException e) {
            System.err.println("Error no esperado en el tester: " + e.getMessage());
            e.printStackTrace();
        }
    }
}