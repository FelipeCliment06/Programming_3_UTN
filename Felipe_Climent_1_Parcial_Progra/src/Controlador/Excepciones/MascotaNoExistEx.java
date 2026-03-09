package Controlador.Excepciones;

public class MascotaNoExistEx extends RuntimeException {
    public MascotaNoExistEx(String message) {
        super(message);
    }
}
