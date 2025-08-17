package com.stripe.system.service.interfaces;

import com.stripe.system.dto.CreatePaymentDto;
import com.stripe.system.dto.PaymentDTO;

public interface PaymentService {
	public PaymentDTO createPayment(CreatePaymentDto createPaymentDto);

	public PaymentDTO getPayment(String id);
	public PaymentDTO expirePayment(String id);

}
