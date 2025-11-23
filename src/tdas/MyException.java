package tdas;

public class MyException extends RuntimeException {
    /**
     * Excepción personalizada para errores del TDA (ej. falta de precondición).
     */
    public MyException(String mensaje) {
        super(mensaje);
    }
}