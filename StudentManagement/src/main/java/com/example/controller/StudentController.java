package com.example.controller;

import com.example.entity.Student;
import com.example.service.StudentService;

import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.PathVariable;
import io.micronaut.http.annotation.Post;
import jakarta.inject.Inject;

@Controller
public class StudentController {
	
	@Inject
	StudentService studentService;
	
	@Post("addstudent")
	public void addStudent(@Body Student student)
	{
		studentService.saveStudentData(student);
		
	}
	
	@Get("get/{id}")
	public Student getStudent(@PathVariable int id)
	{
		return studentService.getStudent(id);
	}
	
	

}
