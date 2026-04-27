package com.hulkhiretech.payments.pojo;

import lombok.Data;

import io.swagger.v3.oas.annotations.media.Schema;

@Data
@Schema(name = "LineItem", description = "An item to be charged in the payment session")
public class LineItem {
	
	@Schema(description = "ISO currency code for the item (3-letter, lowercase or uppercase)", example = "USD", required = true)
	private String currency;
	
	@Schema(description = "Display name of the product", example = "T-shirt", required = true)
	private String productName;
	
	@Schema(description = "Unit amount in the smallest currency unit (e.g., cents). For USD, 1999 = $19.99", example = "1999", required = true)
	private int unitAmount;
	
	@Schema(description = "Quantity of this item", example = "2", required = true)
	private int quantity;

}