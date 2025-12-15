package exceptions;

public class FileFormatException extends Exception {
    
	private static final long serialVersionUID = 1L;

	public FileFormatException(String message) {
        super(message);
    }
    
    public FileFormatException(String message, Throwable cause) {
        super(message, cause);
    }
}
