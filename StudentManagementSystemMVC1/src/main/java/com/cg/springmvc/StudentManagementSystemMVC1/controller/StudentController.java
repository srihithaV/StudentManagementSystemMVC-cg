package com.cg.springmvc.StudentManagementSystemMVC1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.cg.springmvc.StudentManagementSystemMVC1.entity.Student;
import com.cg.springmvc.StudentManagementSystemMVC1.service.StudentService;


@Controller
@RequestMapping("/students") // like a base one(common for everything)
public class StudentController {
	@Autowired
	StudentService service;
	//1.show all list of students
	@GetMapping
	public ModelAndView viewHomePage(ModelAndView mav)
	{
		mav.addObject("listStudents",service.getAllStudents());
		mav.setViewName("index");
		return mav;
	}
	
	//2.Show create newForm Student
	@GetMapping("/new")
	public ModelAndView showNewStudentForm(ModelAndView mav)
	{
		mav.addObject("student", new Student());
		mav.setViewName("create");
		return mav;
	}
	
	//3.save new student
	@PostMapping("/save")
	public String saveStudent(@ModelAttribute("student") Student s) //@ModelAttribute when you wanna fetch the whole data..like reqParameter() g=for singl;e element
	{
	service.saveStudent(s);
	return "redirect:/students";
	}
	
	//4.show form to editStudent
	@GetMapping("/edit/{id}")
	 public ModelAndView showEditStudentForm(@PathVariable("id") long id,ModelAndView mav)
	 {
		 mav.addObject("student",service.getStudentById(id));
		 mav.setViewName("edit");
		 return mav;
	 }
	
	//5.Update Student
	@PostMapping("/update/{id}")
	public String updateStudent(@PathVariable("id") long id, @ModelAttribute("student") Student s)
	{
       Student existing = service.getStudentById(id);
       existing.setName(s.getName());
       existing.setDepartment(s.getDepartment());
       existing.setEmail(s.getEmail());
       service.saveStudent(existing);
		return "redirect:/students";
	}
	 
	//6.delete student
	@GetMapping("delete/{id}")
	public String deleteStudent(@PathVariable("id") long id)
	{
		service.deleteStudent(id);
		return "redirect:/students";
	}

}
