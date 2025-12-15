package exceptions;

public class InvalidMarkException extends Exception {
    
	private static final long serialVersionUID = 1L;

	public InvalidMarkException(String message) {
        super(message);
    }
    
    public InvalidMarkException(String message, Throwable cause) {
        super(message, cause);
    }
}
