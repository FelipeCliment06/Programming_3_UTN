package Controlador.Excepciones;

public class TurnoNoValidoEx extends RuntimeException {
    public TurnoNoValidoEx(String message) {
        super(message);
    }
}
