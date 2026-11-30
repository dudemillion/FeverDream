/**
 * Custom exception that catches an invalid user ID.
 * InvalidUserIDException
 */

public class InvalidUserIDException extends Exception {
    public InvalidUserIDException(String message) {
        super(message);
    }
}
