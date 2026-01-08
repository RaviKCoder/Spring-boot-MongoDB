package com.ravi.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.ravi.document.Student;

public interface IStudentRepository extends MongoRepository<Student,String> {

}
