package com.stripe.system.controller;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stripe.system.dto.CreatePaymentDto;
import com.stripe.system.dto.PaymentDTO;
import com.stripe.system.pojo.CreatePaymentReq;
import com.stripe.system.pojo.PaymentReq;
import com.stripe.system.service.interfaces.PaymentService;


import lombok.extern.slf4j.Slf4j;




@Slf4j
@RestController()
@RequestMapping("v1/payments")
public class PaymentController {
	
	private PaymentService paymentService;
	private ModelMapper modelMapper;

	public PaymentController(PaymentService paymentService ,ModelMapper modelMapper) {
		super();
		this.paymentService = paymentService;
		this.modelMapper=modelMapper;
	}


	@PostMapping
	public ResponseEntity<PaymentReq> createPayment(@RequestBody CreatePaymentReq createPaymentReq) {
		System.out.println("createPayment Invoked:-"+createPaymentReq);
		
		CreatePaymentDto paymentDTO=modelMapper.map(createPaymentReq,CreatePaymentDto.class); //convert to Dto 
    
	System.out.println(paymentDTO);
	
	
	
		PaymentDTO res=paymentService.createPayment(paymentDTO);//its just simply call the service method
		PaymentReq paymentReq=modelMapper.map(res,PaymentReq.class);
	
		System.out.println("Convert PaymentDTO to paymentReq:"+paymentReq);
		

		return new ResponseEntity<>(paymentReq,HttpStatus.CREATED);
		
		
	}
	
	
	@GetMapping("/{id}")
	public ResponseEntity<PaymentReq> retrivePayment(@PathVariable String id) {
		System.out.println("Get Session Invoked "+id);
		
		PaymentDTO res=paymentService.getPayment(id);
		PaymentReq paymentReq=modelMapper.map(res,PaymentReq.class);
System.out.println("Convert PaymentDTO to paymentReq:(dto to pojo)"+paymentReq);
		

		return new ResponseEntity<>(paymentReq,HttpStatus.OK);
		
	}
	
	@PostMapping("/{id}/expire")
	public ResponseEntity<PaymentReq> expirePayment(@PathVariable String id) {
		System.out.println("expire Session Invoked "+id);
		
		PaymentDTO res=paymentService.getPayment(id);
		PaymentReq paymentReq=modelMapper.map(res,PaymentReq.class);
System.out.println("Convert PaymentDTO to paymentReq:(dto to pojo)"+paymentReq);
		

		return new ResponseEntity<>(paymentReq,HttpStatus.OK);
		
	}
	
	
	
}
