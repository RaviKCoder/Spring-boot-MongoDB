package com.ravi.service;

import java.util.List;

import com.ravi.document.Student;

public interface IStudentService {
	
	public  String saveStudentRecord(Student student);
	
	public String saveAllStudent(List<Student> list);
	
	public Iterable<Student> showAllStudent();
	
	public Student showStudentById(String id);
	
	public String deleteStudentById(String id);
	
	public Long countRecord();
}
