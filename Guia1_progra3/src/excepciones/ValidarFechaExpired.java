package excepciones;

public class ValidarFechaExpired extends RuntimeException {
    public ValidarFechaExpired(String message) {
        super(message);
    }
}
