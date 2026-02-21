package com.cg.springmvc.StudentManagementSystemMVC1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.springmvc.StudentManagementSystemMVC1.entity.Student;
import com.cg.springmvc.StudentManagementSystemMVC1.repo.StudentRepository;
@Service
public class StudentServiceImpl implements StudentService {
	@Autowired
	StudentRepository repo; // all crud operations are predefined in JpaRepository, and i.e is extended by studentRepository
	//thats y we are creating object repo, so that we can directly use those functions
	@Override
	public List<Student> getAllStudents() {
		// TODO Auto-generated method stub
		return repo.findAll(); //predefined method to fetch all the students
	}

	@Override
	public Student getStudentById(long id) {
		// TODO Auto-generated method stub
		return repo.findById(id).get();  // if we use repo.findById(id), it gives return type optional<student>
		                 //to change that to student we are adding get()
		
	}

	@Override
	public void deleteStudent(long id) {
		// TODO Auto-generated method stub
		repo.deleteById(id);
	}

	@Override
	public void saveStudent(Student s) {
		// TODO Auto-generated method stub
		repo.save(s);
	}

}
