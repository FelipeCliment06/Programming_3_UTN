package excepciones;

public class PagoException extends RuntimeException {
    public PagoException(String message) {
        super(message);
    }
}
