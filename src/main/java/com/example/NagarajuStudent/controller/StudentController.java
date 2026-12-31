package com.example.NagarajuStudent.controller;
import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.example.NagarajuStudent.service.*;
import com.example.NagarajuStudent.entity.*;
@RestController
@RequestMapping("/students")
public class StudentController {
	private final StudentService service;
	
	public StudentController(StudentService service) {
		this.service=service;
	}
	
	//getallstudents
	@GetMapping
	public List<Student> getAllStudents(){
		return service.getAllStudents();
	}
	
	@GetMapping("/{id}")
	public Student getById(@PathVariable Long id) {
		return service.getById(id);
	}
	@PostMapping
	public Student addStd(@RequestBody Student std) {
		return service.addStd(std);
	}
	@DeleteMapping("/{id}")
	public void deleteStd(@PathVariable Long id) {
		 service.deleteById(id);
	}
	@PutMapping("/{id}")
	public Student updateStd(@PathVariable Long id,@RequestBody Student std) {
		return service.updateStd(id, std);
	}
	@PatchMapping("/{id}")
	public Student patchStd(@PathVariable Long id,@RequestBody Student std) {
		return service.patchStd(id, std);
	}
}
