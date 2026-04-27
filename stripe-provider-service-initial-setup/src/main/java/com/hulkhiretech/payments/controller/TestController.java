package com.hulkhiretech.payments.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hulkhiretech.payments.pojo.TestRequest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/test")
@RequiredArgsConstructor
public class TestController {
	
	private final ObjectMapper objectMapper;
	
	@GetMapping
	public String myMethod(@RequestParam int val1,@RequestParam int val2) {
		log.info("Inside myMethod of TestController val1: {}, val2: {}", val1, val2);
		
		return "Hello from TestController myMethod() + val1: " + val1 + ", val2: " + val2;
	}
	
	@PostMapping("/post/hello/{pv1}/{pv2}/world/789")
	public String myMethodPost(@RequestParam int val1,@RequestParam int val2,
			@PathVariable("pv1") String pathVar1,
			@PathVariable("pv2") String pathVar2,
			@RequestHeader("my-header") String myHeader,
			@RequestBody String requestBody) {
		log.info("Inside myMethodPost of TestController val1: {}, val2: {},pathVar1:{},pathVar2:{}, my-header:{}, requestBody:{}", val1, val2, pathVar1, pathVar2, myHeader, requestBody);
		
		TestRequest testRequest = convertJsonReqtojavaObj(requestBody);
		log.info("Converted TestRequest object: {}", testRequest);
		
		
		int sum = testRequest.getNum1() + testRequest.getNum2();
		log.info("Sum of num1 and num2 from TestRequest: {}", sum);
		
		return "Hello from TestController myMethodPost() "
				+ "\n val1: " + val1 + " val2: " + val2 
				+ "\n pathVar1: " + pathVar1
				+ "\n pathVar2: " + pathVar2 
				+ "\n my-header: " + myHeader 
				+ "\n requestBody: " + requestBody
				+ "\n testRequest:"+ testRequest
				+ "\n sum: " + sum;
		
	}
	
	//create a method convert JsonReqtojavaObj()
	//input is jsonRequestString & output is TestRequest java object
	//Use Jackson library for conversion
	
	private TestRequest convertJsonReqtojavaObj(String jsonRequestString) {
		
		TestRequest testRequest = null;
		try {
			testRequest = objectMapper.readValue(jsonRequestString, TestRequest.class);
		} catch (JsonProcessingException e) {
			log.error("Error converting JSON to Java object: {}", e.getMessage());
		}
		return testRequest;
	}
	
	
	
}
