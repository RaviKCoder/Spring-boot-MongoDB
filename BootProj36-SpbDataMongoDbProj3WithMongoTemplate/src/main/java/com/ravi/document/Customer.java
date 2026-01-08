package com.ravi.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Document(collection = "CUSTOMER_DETAILS")
@Data
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
public class Customer {
	
	@Id
	private String id;
	
	@NonNull
	private String sname;
	
	@NonNull
	private String cadd;
	
	@NonNull
	private Long mobileNo;
	
	@NonNull
	private Double billAmt;
}
