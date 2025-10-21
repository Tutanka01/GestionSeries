package fr.pau.univ.series.exception;

public class SaisonException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public SaisonException(String message) {
		super(message);
	}

	public SaisonException(Throwable cause) {
		super(cause);
	}

	public SaisonException(String message, Throwable cause) {
		super(message, cause);
	}

}
