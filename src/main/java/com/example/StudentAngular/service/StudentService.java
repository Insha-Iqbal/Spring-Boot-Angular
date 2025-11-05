package com.example.StudentAngular.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.example.StudentAngular.entity.Student;
import com.example.StudentAngular.repository.StudentRepository;
import com.example.StudentAngular.util.ResponseStructure;

@Service
public class StudentService {
	@Autowired
	public StudentRepository repository;
	
	@Autowired
	public ResponseStructure<Student> res;
	
	public ResponseStructure<Student> saveStudent(Student s) {
		Student st=repository.save(s);
		res.setStatus(HttpStatus.OK.name());
		res.setMessage("Inserted");
		res.setData(st);
		return res;
	}

	public ResponseStructure<Student> getData(Student s) {
		Optional<Student> opt=repository.findByUsernameAndPassword(s.getUsername(), s.getPassword());
		if(opt.isPresent()) {
			res.setStatus("success");
			res.setMessage("Student found");
			res.setData(opt.get());
		}
		else {
			res.setStatus("Error");
			res.setMessage("Invalid credentials");
            res.setData(null);
		}
		return res;
	}

	public ResponseStructure<Student> updateStudent(Student s){
		if (s.getId()==null) {
            res.setStatus("error");
            res.setMessage("Missing student ID");
            return res;
        }
		if(repository.existsById(s.getId())) {
			Student st=repository.save(s);
			res.setStatus("OK");
			res.setMessage("updated");
			res.setData(st);
		}
		else {
			res.setStatus("Error");
			res.setMessage("Student not found");
		}
		return res;
	}
	
	public ResponseStructure<Student> deleteStudent(Long id) {
		if(repository.existsById(id)) {
			repository.deleteById(id);
			res.setStatus("success");
			res.setMessage("deleted");
		}
		else {
            res.setStatus("error");
            res.setMessage("Student not found");
        }
		return res;		
	}
	
	public ResponseStructure<List<Student>> getAllStudents() {
	    List<Student> students = repository.findAll();
	    ResponseStructure<List<Student>> res = new ResponseStructure<>();
	    if (students.isEmpty()) {
	        res.setStatus("error");
	        res.setMessage("No students found");
	        res.setData(null);
	    } else {
	        res.setStatus("OK");
	        res.setMessage("Fetched all students");
	        res.setData(students);
	    }
	    return res;
	}
	
	public ResponseStructure<Student> getStudentById(Long id) {
	    ResponseStructure<Student> rs = new ResponseStructure<>();
	    Optional<Student> opt = repository.findById(id);
	    if (opt.isPresent()) {
	        rs.setData(opt.get());
	        rs.setMessage("Student found");
	        rs.setStatus("success");
	    } else {
	        rs.setData(null);
	        rs.setMessage("Student not found");
	        rs.setStatus("failed");
	    }
	    return rs;
	}

}
