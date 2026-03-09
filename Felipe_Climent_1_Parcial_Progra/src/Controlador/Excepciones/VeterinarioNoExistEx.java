package Controlador.Excepciones;

public class VeterinarioNoExistEx extends RuntimeException {
    public VeterinarioNoExistEx(String message) {
        super(message);
    }
}
