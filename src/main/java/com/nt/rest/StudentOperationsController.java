package com.nt.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.model.Student;

@RestController
@RequestMapping("/student-api")
public class StudentOperationsController {
	
	@GetMapping("/report")
	public ResponseEntity<Student> showStudent(){
		Student st=new Student(1001,"Bhushan Patil","Nandurbar",67.09);
		return new ResponseEntity<Student>(st,HttpStatus.OK);
	}

}
