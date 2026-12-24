package com.sai_acintyo.exception;

public class DuplicateResourceException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public DuplicateResourceException() {
		super();
	}
	public DuplicateResourceException(String msg) {
		super(msg);
	}

}
