package com.hulkhiretech.payments.constant;

public enum ErrorCodeEnum {
GENERIC_ERROR("30000", "An unexpected error occurred"),
	
    REQUEST_BODY_MISSING("30001", "Request body is missing"),
    SUCCESS_URL_MISSING("30002", "Success URL is missing"),
    SUCCESS_URL_INVALID("30003", "Success URL is invalid"),
    CANCEL_URL_MISSING("30004", "Cancel URL is missing"),
    CANCEL_URL_INVALID("30005", "Cancel URL is invalid"),
    LINE_ITEMS_MISSING("30006", "Line items are missing or empty"),
    LINE_ITEM_NULL("30007", "Line item is null"),
    LINE_ITEM_CURRENCY_MISSING("30008", "Line item currency is missing"),
    LINE_ITEM_CURRENCY_INVALID("30009", "Line item currency is invalid"),
    LINE_ITEM_PRODUCTNAME_MISSING("30010", "Line item productName is missing"),
    LINE_ITEM_UNITAMOUNT_INVALID("30011", "Line item unitAmount must be greater than 0"),
    LINE_ITEM_QUANTITY_INVALID("30012", "Line item quantity must be greater than 0"),

	ERROR_CONNECTING_TO_EXTERNAL_SERVICE("30013", "Error connecting to external payment service"),
		STRIPE_API_ERROR("30014", "<Dynamically prepare based on stripe error response>"), 
		INVALID_STRIPE_RESPONSE("30015", "Invalid response received from Stripe API");
	
    private final String code;
    private final String message;

    ErrorCodeEnum(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
