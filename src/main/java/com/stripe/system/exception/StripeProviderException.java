package com.stripe.system.exception;

import org.springframework.http.HttpStatus;

public class StripeProviderException extends RuntimeException {
	private final String errorCode;
	private final String errorMessage;
	private final HttpStatus httpStatus;
	
	
	public StripeProviderException(String errorCode, String errorMessage,HttpStatus httpStatus) {
		super();
		this.errorCode = errorCode;
		this.errorMessage = errorMessage;
		this.httpStatus=httpStatus;
	}


	public String getErrorCode() {
		return errorCode;
	}


	public String getErrorMessage() {
		return errorMessage;
	}

	

	public HttpStatus getHttpStatus() {
		return httpStatus;
	}


	@Override
	public String toString() {
		return "StripeProviderException [errorCode=" + errorCode + ", errorMessage=" + errorMessage + "]";
	}
	
	

}
