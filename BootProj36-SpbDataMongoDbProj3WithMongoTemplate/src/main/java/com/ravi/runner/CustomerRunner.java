package com.ravi.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.ravi.document.Customer;
import com.ravi.service.ICustomerService;

@Component
public class CustomerRunner implements CommandLineRunner {

	@Autowired
	
	ICustomerService customerService;
	
	@Override
	public void run(String... args) throws Exception {
		
		try {
			String registerCustomer = customerService.registerCustomer(new Customer("Aryan", "hyd", 1234567890L, 556.0));
			System.out.println(registerCustomer);
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
