package lab11.exception;

public class TaskValidationException extends Exception {
    public TaskValidationException(String message) {
        super(message);
    }
}