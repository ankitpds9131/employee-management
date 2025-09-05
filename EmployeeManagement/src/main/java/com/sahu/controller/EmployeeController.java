package com.sahu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sahu.dto.EmployeeDTO;
import com.sahu.service.EmployeeService;

@RestController
public class EmployeeController {

	@Autowired
	private EmployeeService service;
	
	private Double amount = 10000.0; //11000 - Bank

	@GetMapping("/byEmp")
	public EmployeeDTO fetchEmployee(@RequestParam Long empId) {
		return service.fetchEmployee(empId);

	}

	@GetMapping("/findAll")
	public List<EmployeeDTO> allDetails() {
		return service.findAll();
	}
	
	@GetMapping("/fetchAmount")
	public double fetchAmount() {
		return amount;
	}
	
	//Lock (Method)
	
	//Thread1 - updateAmountGpay
	//Thread2 - updateAmount-Bank
	@PostMapping("/updateAmount")
	public synchronized double updateAmount(@RequestParam Double amount,@RequestParam long sleepTime) throws InterruptedException {

		//10000
		double existingAmount = this.amount;
		
		//10000
		System.out.println("Current Amount is: "+existingAmount);
		
		//sleet
		Thread.sleep(sleepTime);
		
		this.amount=existingAmount+amount;
		
		
		
		return this.amount;
	}
	

}
