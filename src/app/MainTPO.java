package app;
import java.util.Scanner;
import abb.Test;
import abb.Test;                       
import test.TestGrafoListaAdyacencia;   

public class MainTPO {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("===== TPO UNIFICADO =====");
            System.out.println("1. Probar ABB (Clase 8)");
            System.out.println("2. Probar Grafo Matriz (TPO2_E10_E2)");
            System.out.println("3. Probar Grafo Lista de Adyacencia (nacho)");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            String linea = sc.nextLine();
            try {
                opcion = Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1:
                    // Árbol binario de búsqueda / diccionario
                    System.out.println("\n>> Ejecutando pruebas de ABB (Clase 8)\n");
                    Test.main(null);
                    break;
                case 2:
                    // Grafo con matriz de adyacencia
                    System.out.println("\n>> Ejecutando TesterE10E2 (Grafo Matriz)\n");
                    TesterE10E2.main(null);
                    break;
                case 3:
                    // Grafo con listas de adyacencia
                    System.out.println("\n>> Ejecutando TestGrafoListaAdyacencia (listas de adyacencia)\n");
                    TestGrafoListaAdyacencia.main(null);
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida, intenta de nuevo.");
            }

            System.out.println();
        } while (opcion != 0);

        sc.close();
    }
}

