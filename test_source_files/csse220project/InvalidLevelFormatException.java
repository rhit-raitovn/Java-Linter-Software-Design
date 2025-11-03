package mainApp;

/**
 * Class: InvalidLevelFormatException
 * 
 * @author Gaurav
 * @Purpose to handle exceptions related to invalid level format input
 * 
 *          <pre>
 * For example: 
 * 
 * 	try {
 *	    canvas.loadLevel(levelBad);
 *	} catch (InvalidLevelFormatException e) {
 *	    System.err.println(e.getMessage());
 *	}
 *
 *          </pre>
 */
@SuppressWarnings("serial")
public class InvalidLevelFormatException extends Exception {

	/** The message. */
	private String message;

	/**
	 * Instantiates a new invalid level format exception.
	 *
	 * @param msg the message
	 */
	public InvalidLevelFormatException(String msg) {
		message = msg;
	}

	/**
	 * Gets the message.
	 *
	 * @return the message
	 */
	public String getMessage() {
		return "InvalidLevelFormatException: " + message;
	}
} // end InvalidLevelFormatException
