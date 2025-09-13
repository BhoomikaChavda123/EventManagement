package com.example.EventManagement.Exception;

public class BookingNotAllowedException extends RuntimeException {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public BookingNotAllowedException(String message) {
        super(message);
    }
}
