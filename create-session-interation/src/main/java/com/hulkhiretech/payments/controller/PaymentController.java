package com.hulkhiretech.payments.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hulkhiretech.payments.pojo.CreatePaymentReq;
import com.hulkhiretech.payments.pojo.PaymentResponse;
import com.hulkhiretech.payments.service.interfaces.PaymentService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/v1/payments")
@Slf4j
@RequiredArgsConstructor
@Tag(name = "Payments", description = "APIs to create and manage Stripe payment sessions")
public class PaymentController {
	
	private final PaymentService paymentService;
	
	@PostMapping
	@Operation(summary = "Create a payment session",
		description = "Creates a payment session and returns a Stripe session id and hosted page URL. Provide success and cancel URLs and a list of line items to charge.")
	@ApiResponses(value = {
		@ApiResponse(responseCode = "200", description = "Payment session created successfully",
			content = @Content(mediaType = "application/json", schema = @Schema(implementation = PaymentResponse.class))),
		@ApiResponse(responseCode = "400", description = "Invalid request parameters", content = @Content),
		@ApiResponse(responseCode = "500", description = "Server error while creating payment", content = @Content)
	})
	public PaymentResponse createPayment(
			@RequestBody CreatePaymentReq createPaymentReq) {
		log.info("Creating payment... createPaymentReq: {}", createPaymentReq);
		// Simulate payment processing logic here
		PaymentResponse paymentResponse = paymentService.createPayment(createPaymentReq);
		log.info("Payment response: {}", paymentResponse);
		
		return paymentResponse;
	}
}