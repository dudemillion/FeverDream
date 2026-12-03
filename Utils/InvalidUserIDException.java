package Utils;
/**
 * Custom exception that catches an invalid user ID.
 */
public class InvalidUserIDException extends Exception {
    /**
     * Returns the base exception message.
     * @param message The exception message.
     */
    public InvalidUserIDException(String message) {
        super(message);
    }
}
