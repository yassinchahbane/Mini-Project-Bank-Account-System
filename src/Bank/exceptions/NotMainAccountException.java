package Bank.exceptions;

public class NotMainAccountException extends Exception {
    public NotMainAccountException(String message) {
        super(message);
    }
}
