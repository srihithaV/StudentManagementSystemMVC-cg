package com.cg.springmvc.StudentManagementSystemMVC1.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cg.springmvc.StudentManagementSystemMVC1.entity.Student;
@Repository
public interface StudentRepository extends JpaRepository<Student,Long>{

}
