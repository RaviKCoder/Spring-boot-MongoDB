package com.ravi.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Document(collection="STUDENT")
@Data
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
public class Student {
	
	@Id
	private String studentId;
	
	@NonNull
	private String studentName;
	
	@NonNull
	private String department;
	
	@NonNull
	private Double marks;

}
