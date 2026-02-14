package exercise;

public class InvalidProductException extends Exception {

    public InvalidProductException() {
        super("Invalid product data!");
    }

    public InvalidProductException(String message) {
        super(message);
    }

    public InvalidProductException(String message, Throwable cause) {
        super(message, cause);
    }
}

