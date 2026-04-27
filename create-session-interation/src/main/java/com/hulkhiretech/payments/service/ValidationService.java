package com.hulkhiretech.payments.service;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.hulkhiretech.payments.constant.ErrorCodeEnum;
import com.hulkhiretech.payments.exception.StripeProviderException;
import com.hulkhiretech.payments.pojo.CreatePaymentReq;
import com.hulkhiretech.payments.pojo.LineItem;

import lombok.extern.slf4j.Slf4j;

/**
 * Service responsible for validating incoming CreatePaymentReq objects.
 */
@Service
@Slf4j
public class ValidationService {

    /**
     * Validate the create payment request. If any validation fails, a
     * StripeProviderException is thrown with a specific error code and HttpStatus.
     */
    public void isValid(CreatePaymentReq req) {
        if (req == null) {
            log.error("CreatePaymentReq is null");
            throw new StripeProviderException(
                    ErrorCodeEnum.REQUEST_BODY_MISSING.getCode(),
                    ErrorCodeEnum.REQUEST_BODY_MISSING.getMessage(),
                    HttpStatus.BAD_REQUEST
            );
        }

        // successUrl
        if (req.getSuccessUrl() == null || req.getSuccessUrl().trim().isEmpty()) {
            log.error("Success URL is missing");
            throw new StripeProviderException(
                    ErrorCodeEnum.SUCCESS_URL_MISSING.getCode(),
                    ErrorCodeEnum.SUCCESS_URL_MISSING.getMessage(),
                    HttpStatus.BAD_REQUEST
            );
        }
        if (!isValidUrl(req.getSuccessUrl())) {
            log.error("Success URL is invalid: {}", req.getSuccessUrl());
            throw new StripeProviderException(
                    ErrorCodeEnum.SUCCESS_URL_INVALID.getCode(),
                    ErrorCodeEnum.SUCCESS_URL_INVALID.getMessage(),
                    HttpStatus.BAD_REQUEST
            );
        }

        // cancelUrl
        if (req.getCancelUrl() == null || req.getCancelUrl().trim().isEmpty()) {
            log.error("Cancel URL is missing");
            throw new StripeProviderException(
                    ErrorCodeEnum.CANCEL_URL_MISSING.getCode(),
                    ErrorCodeEnum.CANCEL_URL_MISSING.getMessage(),
                    HttpStatus.BAD_REQUEST
            );
        }
        if (!isValidUrl(req.getCancelUrl())) {
            log.error("Cancel URL is invalid: {}", req.getCancelUrl());
            throw new StripeProviderException(
                    ErrorCodeEnum.CANCEL_URL_INVALID.getCode(),
                    ErrorCodeEnum.CANCEL_URL_INVALID.getMessage(),
                    HttpStatus.BAD_REQUEST
            );
        }

        // lineItems
        List<LineItem> items = req.getLineItems();
        if (items == null || items.isEmpty()) {
            log.error("Line items are missing or empty");
            throw new StripeProviderException(
                    ErrorCodeEnum.LINE_ITEMS_MISSING.getCode(),
                    ErrorCodeEnum.LINE_ITEMS_MISSING.getMessage(),
                    HttpStatus.BAD_REQUEST
            );
        }

        // validate each line item
        for (int i = 0; i < items.size(); i++) {
            LineItem it = items.get(i);
            if (it == null) {
                log.error("Line item at index {} is null", i);
                throw new StripeProviderException(
                        ErrorCodeEnum.LINE_ITEM_NULL.getCode(),
                        ErrorCodeEnum.LINE_ITEM_NULL.getMessage(),
                        HttpStatus.BAD_REQUEST
                );
            }

            if (it.getCurrency() == null || it.getCurrency().trim().isEmpty()) {
                log.error("Line item currency missing at index {}", i);
                throw new StripeProviderException(
                        ErrorCodeEnum.LINE_ITEM_CURRENCY_MISSING.getCode(),
                        ErrorCodeEnum.LINE_ITEM_CURRENCY_MISSING.getMessage(),
                        HttpStatus.BAD_REQUEST
                );
            }
            // basic currency format check (3 letters)
            String cur = it.getCurrency().trim();
            if (cur.length() != 3) {
                log.error("Line item currency invalid at index {}: {}", i, cur);
                throw new StripeProviderException(
                        ErrorCodeEnum.LINE_ITEM_CURRENCY_INVALID.getCode(),
                        ErrorCodeEnum.LINE_ITEM_CURRENCY_INVALID.getMessage(),
                        HttpStatus.BAD_REQUEST
                );
            }

            if (it.getProductName() == null || it.getProductName().trim().isEmpty()) {
                log.error("Line item productName missing at index {}", i);
                throw new StripeProviderException(
                        ErrorCodeEnum.LINE_ITEM_PRODUCTNAME_MISSING.getCode(),
                        ErrorCodeEnum.LINE_ITEM_PRODUCTNAME_MISSING.getMessage(),
                        HttpStatus.BAD_REQUEST
                );
            }

            if (it.getUnitAmount() <= 0) {
                log.error("Line item unitAmount invalid at index {}: {}", i, it.getUnitAmount());
                throw new StripeProviderException(
                        ErrorCodeEnum.LINE_ITEM_UNITAMOUNT_INVALID.getCode(),
                        ErrorCodeEnum.LINE_ITEM_UNITAMOUNT_INVALID.getMessage(),
                        HttpStatus.BAD_REQUEST
                );
            }

            if (it.getQuantity() <= 0) {
                log.error("Line item quantity invalid at index {}: {}", i, it.getQuantity());
                throw new StripeProviderException(
                        ErrorCodeEnum.LINE_ITEM_QUANTITY_INVALID.getCode(),
                        ErrorCodeEnum.LINE_ITEM_QUANTITY_INVALID.getMessage(),
                        HttpStatus.BAD_REQUEST
                );
            }
        }

        // all validations passed
        log.debug("CreatePaymentReq validation passed");
    }

    private boolean isValidUrl(String urlStr) {
        try {
            URL url = new URL(urlStr);
            String protocol = url.getProtocol();
            return "http".equalsIgnoreCase(protocol) || "https".equalsIgnoreCase(protocol);
        } catch (MalformedURLException e) {
            return false;
        }
    }
}