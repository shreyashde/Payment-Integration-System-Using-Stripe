package com.hulkhiretech.payments.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hulkhiretech.payments.pojo.CreateEmpReq;
import com.hulkhiretech.payments.pojo.EmployeeResponse;

import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@RequestMapping("/v2/employees")
public class EmployeeControllerV2 {
	
	@PostMapping
	public EmployeeResponse createEmployee(
			@RequestBody CreateEmpReq createEmpReq) {
		log.info("Inside createEmployee of EmployeeController" + " createEmpReq: {}", createEmpReq);
		
		EmployeeResponse empResp = new EmployeeResponse();
		empResp.setId("emp123");//TODO dummy response
		
		log.info("EmployeeResponse created: {}", empResp);
		
		return empResp;
	}
	
	@PostMapping("/{id}")
	public EmployeeResponse updateEmployee(
			@RequestBody CreateEmpReq createEmpReq,
			@PathVariable String id) {
		log.info("Inside createEmployee of EmployeeController" + " createEmpReq: {}", createEmpReq);
		
		EmployeeResponse empResp = new EmployeeResponse();
		empResp.setId("emp123");//TODO dummy response
		
		log.info("EmployeeResponse created: {}", empResp);
		
		return empResp;
	}
	
	
	@GetMapping
	public List<EmployeeResponse> getAllEmployees() {
		
		log.info("Inside getEmployee of EmployeeController ");
		
		EmployeeResponse empResp = new EmployeeResponse();
		empResp.setId("id1");//TODO dummy response
		
		log.info("EmployeeResponse object: {}", empResp);
		
		//create dummy list of EmployeeResponse
		List<EmployeeResponse> empRespList = List.of(empResp);
		return empRespList;
	}
}
