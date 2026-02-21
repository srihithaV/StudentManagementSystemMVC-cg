package com.cg.springmvc.StudentManagementSystemMVC1.service;

import java.util.List;

import com.cg.springmvc.StudentManagementSystemMVC1.entity.Student;

public interface StudentService {
public List<Student> getAllStudents();
public Student getStudentById(long id);
public void deleteStudent(long id);
public void saveStudent(Student s);

}
