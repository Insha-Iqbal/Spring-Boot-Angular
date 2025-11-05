package com.example.StudentAngular.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.StudentAngular.entity.Student;
import com.example.StudentAngular.service.StudentService;
import com.example.StudentAngular.util.ResponseStructure;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
public class StudentController {
	@Autowired
	public StudentService service;
	
	@PostMapping("/login")
	public ResponseEntity<ResponseStructure<Student>> login(@RequestBody Student s){
		ResponseStructure<Student> details=service.getData(s);
		if("success".equals(details.getStatus())){
			return ResponseEntity.ok(details);
		}
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(details);
	}
	
	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<Student>> saveStudent(@RequestBody Student s) {
		ResponseStructure<Student> st=service.saveStudent(s);
		return new ResponseEntity<ResponseStructure<Student>>(st, HttpStatus.OK);		
	}
	
	@PutMapping("/update")
	public ResponseEntity<ResponseStructure<Student>> updateStudent(@RequestBody Student s) {
		ResponseStructure<Student> st=service.updateStudent(s);
		return ResponseEntity.ok(st);	
	}
	@GetMapping("/getid/{id}")
	public ResponseEntity<ResponseStructure<Student>> getStudentById(@PathVariable Long id) {
	    ResponseStructure<Student> st = service.getStudentById(id);
	    return ResponseEntity.ok(st);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<ResponseStructure<Student>> delete(@PathVariable Long id) {
        ResponseStructure<Student> st = service.deleteStudent(id);
        return ResponseEntity.ok(st);
    }
	
	@GetMapping("/students")
    public ResponseEntity<ResponseStructure<List<Student>>> getAllStudents() {
        ResponseStructure<List<Student>> res = service.getAllStudents();
        return ResponseEntity.ok(res);
    }

	
}
