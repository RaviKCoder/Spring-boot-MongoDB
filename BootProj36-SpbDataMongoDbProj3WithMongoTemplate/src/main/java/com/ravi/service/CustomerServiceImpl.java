package com.ravi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import com.ravi.document.Customer;

@Service
public class CustomerServiceImpl implements ICustomerService {

	@Autowired
	private MongoTemplate template;
	
	@Override
	public String registerCustomer(Customer customer) {
		
		Customer insert = template.insert(customer);
		
		return "Customer save successfuly with id: "+insert.getId();
	}

}
