package implementacion;

/**
 * Clase para excepciones personalizadas en la implementación del grafo
 */
public class MyException extends Exception {
    
    /**
     * Constructor de la excepción
     * @param message Mensaje de error
     */
    public MyException(String message) {
        super(message);
    }
}
