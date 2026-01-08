package com.ravi.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Document(collection = "PRODUCT")
@Data
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
public class Product {
	
	@Id
	String id;

	@NonNull
	String name;

	@NonNull
	String category;

	@NonNull
	String brand;

	@NonNull
	Double price;

	
	@NonNull
	Integer stock;

	//@NonNull
	Boolean available;
}
