package com.CMS.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CMS.Entity.Student;
import com.CMS.Repository.StudentRepository;

@Service
public class StudentService {

	 @Autowired
	    private StudentRepository studentRepository;

	    public List<Student> getAllStudents() {
	        return studentRepository.findAll();
	    }

	    public Optional<Student> getStudentById(Long id) {
	        return studentRepository.findById(id);
	    }

	    public Student createStudent(Student student) {
	    	System.out.println(student.getName() + " "+student.getEmail()+ " "+student.getCourse());
	       return studentRepository.save(student);
	    }

	    public Student updateStudent(Long id, Student studentDetails) {
	        return studentRepository.findById(id)
	                .map(student -> {
	                    student.setName(studentDetails.getName());
	                    student.setEmail(studentDetails.getEmail());
	                    student.setCourse(studentDetails.getCourse());
	                    return studentRepository.save(student);
	                })
	                .orElseThrow(() -> new RuntimeException("Student not found with id " + id));
	    }

	    public void deleteStudent(Long id) {
	        studentRepository.deleteById(id);
	    }

}
