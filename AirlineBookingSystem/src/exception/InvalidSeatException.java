package exception;


public class InvalidSeatException extends Exception {

    private String message;

    public InvalidSeatException(String message) {
        super(message);
        this.message = message;
    }

    @Override
    public String getMessage() {
        return "InvalidSeatException: " + message;
    }
}
