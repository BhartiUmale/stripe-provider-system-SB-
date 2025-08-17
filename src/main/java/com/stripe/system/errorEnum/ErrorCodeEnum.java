package com.stripe.system.errorEnum;

public enum ErrorCodeEnum {

	ERROR_3002("3002","unable to connect to stripe PSP"),
	STRIPE_PSP_ERROR("3001"," stripe PSP ERROR"),
	GENERIC_ERROR("3000","General Error");
	private String  errorCode;
	private String errorMessage;
	
	private ErrorCodeEnum(String errorCode, String errorMessage) {
		this.errorCode = errorCode;
		this.errorMessage = errorMessage;
	}

	public String getErrorCode() {
		return errorCode;
	}

	

	public String getErrorMessage() {
		return errorMessage;
	}
	
}
