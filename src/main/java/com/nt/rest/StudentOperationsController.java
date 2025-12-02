package com.nt.rest;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.model.Course;
import com.nt.model.Student;

@RestController
@RequestMapping("/student-api")
public class StudentOperationsController {
	
	@GetMapping("/report")
	public ResponseEntity<Student> showStudent(){
		Student st=new Student(1001,"Bhushan Patil","Nandurbar",67.09,
				                                new Integer[] {40,60,70},List.of("Vishal","Vishwas"),
				                                Set.of(9999999L,545454545L),
				                                Map.of("Aadhar Card",453536,"Voter ID",654563,"PAN No",918967),
				                                new Course("Java FS","Ravishankar",10000.0)
				                                );
		return new ResponseEntity<Student>(st,HttpStatus.OK);
	}
	
	@GetMapping("/reportList")
	public ResponseEntity<List<Course>> showCourses(){
		Course course1=new Course("Full Stack Java", "Hari Krishna Sir",4578.2);
		Course course2=new Course("Full Stack Python","K V Rao Sir",6578.6);
		Course course3=new Course("Full Stack Dot Net","Bangaru Raju Sir",4564.8);
		return new ResponseEntity<List<Course>>(List.of(course1,course2,course3),HttpStatus.OK);
	}

}
