package com.hulkhiretech.payments.pojo;

import lombok.Data;

import io.swagger.v3.oas.annotations.media.Schema;

@Data
@Schema(name = "PaymentResponse", description = "Response returned after creating a payment session")
public class PaymentResponse {
	@Schema(description = "Stripe session identifier for the created payment session", example = "cs_test_a1b2c3d4e5")
	private String stripeSessionId;
	@Schema(description = "Public URL for the hosted payment page where the user can complete payment", example = "https://checkout.stripe.com/pay/cs_test_a1b2c3d4e5")
	private String hostedPageUrl;

}