package com.ravi.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ravi.document.Student;
import com.ravi.repository.IStudentRepository;

@Service
public class StudentServiceImpl implements IStudentService {
	
	@Autowired
	IStudentRepository studentRepository;

	@Override
	public String saveStudentRecord(Student student) {
		Student save = studentRepository.save(student);
		
		String studentId = save.getStudentId();
		return "Student record inserted successfully with id: "+studentId;
	}

	@Override
	public String saveAllStudent(List<Student> list) {
		List<Student> saveAll = studentRepository.saveAll(list);
		
		List<String> ids=new ArrayList<String>();
		
		saveAll.forEach(id->{
			String studentId = id.getStudentId();
			
			ids.add(studentId);
		});
		
		return "List of employee inserted successfully with ids: "+ids;
	}

	@Override
	public Iterable<Student> showAllStudent() {
		List<Student> all = studentRepository.findAll();
		return all;
	}

	@Override
	public Student showStudentById(String id) {
		Optional<Student> byId = studentRepository.findById(id);
		return byId.get();
	}

	@Override
	public String deleteStudentById(String id) {
		studentRepository.deleteById(id);
		return "Student document deleted successfully with id: "+id;
	}

	@Override
	public Long countRecord() {
		long count = studentRepository.count();
		return count;
	}
}
