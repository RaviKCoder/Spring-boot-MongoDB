package com.ravi.runner;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.ravi.document.Student;
import com.ravi.service.IStudentService;

@Component
public class StudentRunner implements CommandLineRunner {
	
	@Autowired
	IStudentService studentService;
	
	Scanner sc=new Scanner(System.in);

	@Override
	public void run(String... args) throws Exception {
		
		while(true) {
			try {
				
				System.out.println("1.Save");
				System.out.println("2.SaveAll");
				System.out.println("3.FindAll");
				System.out.println("4.FindById");
				System.out.println("5.DeleteById");
				System.out.println("6.Count");
				System.out.println("=============");
				System.out.print("Select your choice: ");
				
				Integer choice=Integer.parseInt(sc.next());
				
				switch(choice) {
				
				case 1:
					
					System.out.print("Enter name: ");
					String name=sc.next();
					
					System.out.print("Enter department: ");
					String department=sc.next();
					
					System.out.print("Enter marks: ");
					Double marks=Double.parseDouble(sc.next());
					
					String saveStudentRecord = studentService.saveStudentRecord(new Student(name.toUpperCase(), department.toUpperCase(), marks));
					System.out.println(saveStudentRecord);
					break;
					
				case 2:
					
					System.out.print("how many student document u want to save: ");
					Integer noOfStudent=Integer.parseInt(sc.next());
					
					List<Student> listOfStudent=new ArrayList<Student>();
					
					for(int i=1;i<=noOfStudent;i++) {
						
						
						
						System.out.print("Enter student "+i+" name: ");
						name=sc.next();
						System.out.print("Enter student "+i+" department: ");
						department=sc.next();
						System.out.println("Enter student "+i+" marks");
						marks=Double.parseDouble(sc.next());
			
						Student student=new Student(name.toUpperCase(), department.toUpperCase(), marks);
						
						listOfStudent.add(student);
					}
					
					String saveAllStudent = studentService.saveAllStudent(listOfStudent);
					System.out.println(saveAllStudent);
					break;
					
				case 3:
					
					Iterable<Student> showAllStudent = studentService.showAllStudent();
					
					showAllStudent.forEach(System.out::println);
					break;
					
				case 4:
					
					System.out.print("Enter id: ");
					String id=sc.next();
					
					Student showStudentById = studentService.showStudentById(id);
					System.out.println(showStudentById);
					break;
					
				case 5:
					
					System.out.print("Enter id: ");
					id=sc.next();
					
					String deleteStudentById = studentService.deleteStudentById(id);
					System.out.println(deleteStudentById);
					break;
					
				case 6:
					
					Long countRecord = studentService.countRecord();
					
					System.out.println("Total no of student document is : "+countRecord);
					break;
					
				default :
					throw new IllegalArgumentException("Invalid choice.");
					
				}
					
			}catch(Exception e) {
				e.printStackTrace();
			}
		}

	}

}
