package com.CMS.Controller;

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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.CMS.Entity.Course;
import com.CMS.Repository.CourseRepository;
import com.CMS.Service.CourseService;

@RestController
@RequestMapping("/courses")
@CrossOrigin(origins = "*")
public class CourseController {
	
	 @Autowired
	    private CourseService courseService;

	    @GetMapping("/getAllCourses")
	    public List<Course> getAllCourses() {
	        return courseService.getAllCourses();
	    }

	    @GetMapping("/getCourseById/{id}")
	    public ResponseEntity<Course> getCourseById(@PathVariable Long id) {
	        return courseService.getCourseById(id)
	                .map(course -> ResponseEntity.ok(course))
	                .orElse(ResponseEntity.notFound().build());
	    }

	    @PostMapping("/createCourse")
	    public Course createCourse(@RequestBody Course course) {
	        return courseService.createCourse(course);
	    }

	    @PutMapping("/updateCourse/{id}")
	    public ResponseEntity<Course> updateCourse(@PathVariable Long id, @RequestBody Course courseDetails) {
	        try {
	            return ResponseEntity.ok(courseService.updateCourse(id, courseDetails));
	        } catch (RuntimeException e) {
	            return ResponseEntity.notFound().build();
	        }
	    }

	    @DeleteMapping("/deleteCourse/{id}")
	    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
	        courseService.deleteCourse(id);
	        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	    }
}
