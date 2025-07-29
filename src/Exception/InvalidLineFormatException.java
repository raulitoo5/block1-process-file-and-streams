package Exception;

// When using checked exceptions, we must handle them with try-catch blocks or declare them in the method signature.
// We are using checked exceptions because we are inheriting from Exception.
// To use unchecked exceptions, we must inherit from RuntimeException.

public class InvalidLineFormatException extends Exception{
    private long numberLine;

    public InvalidLineFormatException(String message, long numberLine) {
        super(message);
        this.numberLine = numberLine;
    }

    public long getNumberLine() {
        return numberLine;
    }
}
