package fr.pau.univ.series.exception;

public class EpisodeException extends Exception{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public EpisodeException(String message) {
		super(message);
	}

	public EpisodeException(Throwable cause) {
		super(cause);
	}

	public EpisodeException(String message, Throwable cause) {
		super(message, cause);
	}


}
