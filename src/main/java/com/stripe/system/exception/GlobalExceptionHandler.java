package com.stripe.system.exception;



import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.stripe.system.errorEnum.ErrorCodeEnum;
import com.stripe.system.pojo.ErrorRes;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(StripeProviderException.class)
	public ResponseEntity<ErrorRes> handleStripeProviderException(StripeProviderException ex) {
		ErrorRes errorRes=new ErrorRes();
		errorRes.setErrorCode(ex.getErrorCode());
		errorRes.setErrorMessage(ex.getErrorMessage());
		return new ResponseEntity<>(errorRes,ex.getHttpStatus());
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorRes> handleGenericException(Exception ex) {
		ErrorRes errorRes=new ErrorRes();
		errorRes.setErrorCode(ErrorCodeEnum.GENERIC_ERROR.getErrorCode());
		errorRes.setErrorMessage(ErrorCodeEnum.GENERIC_ERROR.getErrorMessage());
		return new ResponseEntity<>(errorRes,HttpStatus.INTERNAL_SERVER_ERROR);
	}

}
