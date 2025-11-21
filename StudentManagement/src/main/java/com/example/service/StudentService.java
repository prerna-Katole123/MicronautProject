package com.example.service;

import com.example.entity.Student;
import com.example.repo.StudentRepo;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;

@Singleton
public class StudentService {
	@Inject
	StudentRepo studentRepo;
	
	public void saveStudentData(Student student)
	{
		studentRepo.save(student);
	}
	
	public Student getStudent(int id)
	{
		return studentRepo.findById(id).get();
	}
	
	
}
