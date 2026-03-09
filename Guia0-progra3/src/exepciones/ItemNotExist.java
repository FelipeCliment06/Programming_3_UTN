package exepciones;

public class ItemNotExist extends RuntimeException {
    public ItemNotExist(String message) {
        super(message);
    }
}
