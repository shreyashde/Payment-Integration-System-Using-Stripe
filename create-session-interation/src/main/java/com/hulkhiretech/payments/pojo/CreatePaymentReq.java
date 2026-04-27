package com.hulkhiretech.payments.pojo;

import java.util.List;

import lombok.Data;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
@Schema(name = "CreatePaymentReq", description = "Request body to create a payment session. Includes success/cancel URLs and the items to charge.")
public class CreatePaymentReq {
	
	@Schema(description = "URL where the user is redirected after successful payment", example = "https://example.com/success", required = true)
	private String successUrl;
	
	@Schema(description = "URL where the user is redirected if they cancel payment", example = "https://example.com/cancel", required = true)
	private String cancelUrl;
	
	@ArraySchema(schema = @Schema(implementation = LineItem.class), arraySchema = @Schema(description = "List of items included in this payment session"))
	List<LineItem> lineItems;
	
	
	

}