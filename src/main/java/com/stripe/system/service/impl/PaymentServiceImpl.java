package com.stripe.system.service.impl;



import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import com.google.gson.Gson;
import com.stripe.system.central.point.HttpRequest;
import com.stripe.system.central.point.HttpServiceEngine;
import com.stripe.system.constance.ConstanceData;
import com.stripe.system.dto.CreatePaymentDto;
import com.stripe.system.dto.LineItemDto;
import com.stripe.system.dto.PaymentDTO;
import com.stripe.system.dto.stripe.StripeError;
import com.stripe.system.dto.stripe.StripeErrorWrapper;
import com.stripe.system.errorEnum.ErrorCodeEnum;
import com.stripe.system.exception.StripeProviderException;
import com.stripe.system.service.interfaces.PaymentService;

@Service
public class PaymentServiceImpl implements PaymentService{

	private HttpServiceEngine httpServiceEngine;
	private Gson gson;

	@Value("${stripe.api_key}")
	private String apiKey;

	@Value("${stripe.create_session.url}")
	private String createSessionUrl ;
	
	@Value("${stripe.get_session.url}")
	private String getSessionUrl ;
	
	@Value("${stripe.expire_session.url}")
	private String expireSessionUrl ;
	
	

	public PaymentServiceImpl(HttpServiceEngine httpServiceEngine,Gson gson) {
		super();
		this.httpServiceEngine = httpServiceEngine;
		this.gson=gson;
	}

	
	
	private PaymentDTO processResponse(ResponseEntity<String> response)
	{
		if(response.getStatusCode().is2xxSuccessful()) {
			PaymentDTO paymentDTO=gson.fromJson(response.getBody(), PaymentDTO.class);
			if(paymentDTO != null & paymentDTO.getUrl()!=null) {
				System.out.println("got success url from stripe. returning payment "+paymentDTO);
				return paymentDTO;
			}
		}

		StripeErrorWrapper errorObj=gson.fromJson(response.getBody(), StripeErrorWrapper.class);
		System.out.println("Error response error"+errorObj);
		if(errorObj!= null && errorObj.getError()!=null) {
			throw new StripeProviderException(ErrorCodeEnum.STRIPE_PSP_ERROR.getErrorCode(),
					prepareErrorMessage(errorObj.getError()),
					HttpStatus.valueOf(response.getStatusCode().value()));
		}
        throw new StripeProviderException(ErrorCodeEnum.GENERIC_ERROR.getErrorCode(),ErrorCodeEnum.GENERIC_ERROR.getErrorMessage(),HttpStatus.INTERNAL_SERVER_ERROR);

	}
	
	
	

	private String prepareErrorMessage(StripeError error) {
		
		return error.getType()+":"+error.getCode()+":"
		+error.getParam()+":"+error.getMessage();
	}



	@Override
	public PaymentDTO createPayment(CreatePaymentDto createPaymentDto) {

		System.out.println(" paymentService implemention Invoked CreatePaymentDTO"+createPaymentDto);

		HttpHeaders httpHeaders=new HttpHeaders();

		
		httpHeaders.setBasicAuth(apiKey, "");
		httpHeaders.add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_FORM_URLENCODED_VALUE );

		MultiValueMap<String, String> requestBody=new LinkedMultiValueMap<>();
		requestBody.add(ConstanceData.MODE,ConstanceData.MODE_PAYMENT);

		requestBody.add(ConstanceData.SUCCESS_URL, createPaymentDto.getSuccessUrl());
		requestBody.add(ConstanceData.CANCEL_URL, createPaymentDto.getCancelUrl());

		for(int i=0;i<createPaymentDto.getLineItem().size();i++) {
			LineItemDto lineItem=createPaymentDto.getLineItem().get(i);
			//			requestBody.add("line_items["+i+"][price_data][currency]", lineItem.getCurrency());
			//			requestBody.add("line_items["+i+"][quantity]", String.valueOf(lineItem.getQuantity()));
			//			requestBody.add("line_items["+i+"][price_data][product_data][name]",lineItem.getProductName());
			//			requestBody.add("line_items["+i+"][price_data][unit_amount]", String.valueOf(lineItem.getUnitAmount()));
			//			
			requestBody.add(String.format(ConstanceData.LINE_ITEMS_CURRENCY,i),lineItem.getCurrency());
			requestBody.add(String.format(ConstanceData.LINE_ITEMS_QUANITY,i),String.valueOf(lineItem.getQuantity()));
			requestBody.add(String.format(ConstanceData.LINE_ITEMS_PRODUCT_NAME,i),lineItem.getProductName());
			requestBody.add(String.format(ConstanceData.LINE_ITEMS_UNIT_AMOUNT,i),String.valueOf(lineItem.getUnitAmount()));


		}


		HttpRequest httpRequest = new HttpRequest();
		httpRequest.setMethod(HttpMethod.POST);

		httpRequest.setUrl(createSessionUrl);
		httpRequest.setHeaders(httpHeaders);
		httpRequest.setRequestBody(requestBody);


		ResponseEntity<String> res=httpServiceEngine.makeHttpCall(httpRequest);
		
		PaymentDTO paymentDTO=processResponse(res);

	
		return paymentDTO ;
	}



	@Override
	public PaymentDTO getPayment(String id) {
		System.out.println("getPayment invoked");
		HttpHeaders httpHeaders=new HttpHeaders();

		httpHeaders.setBasicAuth(apiKey, "");
		httpHeaders.add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE );

		

		HttpRequest httpRequest = new HttpRequest();
		httpRequest.setMethod(HttpMethod.GET);

		httpRequest.setUrl(getSessionUrl.replace("{id}", id));
		httpRequest.setHeaders(httpHeaders);
		httpRequest.setRequestBody("");


		ResponseEntity<String> res=httpServiceEngine.makeHttpCall(httpRequest);

		PaymentDTO paymentDTO=gson.fromJson(res.getBody(), PaymentDTO.class);
		return paymentDTO ;
	}



	



	@Override
	public PaymentDTO expirePayment(String id) {

		System.out.println("expirePayment invoked");
		HttpHeaders httpHeaders=new HttpHeaders();

		httpHeaders.setBasicAuth(apiKey, "");
		httpHeaders.add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE );

		

		HttpRequest httpRequest = new HttpRequest();
		httpRequest.setMethod(HttpMethod.POST);

		httpRequest.setUrl(expireSessionUrl.replace("{id}", id));
		httpRequest.setHeaders(httpHeaders);
		httpRequest.setRequestBody("");


		ResponseEntity<String> res=httpServiceEngine.makeHttpCall(httpRequest);

		PaymentDTO paymentDTO=gson.fromJson(res.getBody(), PaymentDTO.class);
		return paymentDTO ;

	}

}
