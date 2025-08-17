package com.stripe.system.dto;

import java.util.List;



import lombok.Data;

@Data
public class CreatePaymentDto {
	private String successUrl;
	private String cancelUrl;
	private List<LineItemDto> lineItem;
	
	
	
	public String getSuccessUrl() {
		return successUrl;
	}



	public void setSuccessUrl(String successUrl) {
		this.successUrl = successUrl;
	}



	public String getCancelUrl() {
		return cancelUrl;
	}



	public void setCancelUrl(String cancelUrl) {
		this.cancelUrl = cancelUrl;
	}



	public List<LineItemDto> getLineItem() {
		return lineItem;
	}



	public void setLineItem(List<LineItemDto> lineItem) {
		this.lineItem = lineItem;
	}



	@Override
	public String toString() {
		return "CreatePaymentDto [successUrl=" + successUrl + ", cancelUrl=" + cancelUrl + ", lineItem=" + lineItem
				+ "]";
	}
	
	

}
