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

import com.CMS.Entity.Faculty;
import com.CMS.Repository.FacultyRepository;
import com.CMS.Service.FacultyService;

@RestController
@RequestMapping("/faculties")
@CrossOrigin(origins = "*")
public class FacultyController {
	
	 @Autowired
	    private FacultyService facultyService;

	    @GetMapping("/getAllFaculties")
	    public List<Faculty> getAllFaculties() {
	        return facultyService.getAllFaculties();
	    }

	    @GetMapping("/getFacultyById/{id}")
	    public ResponseEntity<Faculty> getFacultyById(@PathVariable Long id) {
	        return facultyService.getFacultyById(id)
	                .map(faculty -> ResponseEntity.ok(faculty))
	                .orElse(ResponseEntity.notFound().build());
	    }

	    @PostMapping("/createFaculty")
	    public Faculty createFaculty(@RequestBody Faculty faculty) {
	        return facultyService.createFaculty(faculty);
	    }

	    @PutMapping("/updateFaculty/{id}")
	    public ResponseEntity<Faculty> updateFaculty(@PathVariable Long id, @RequestBody Faculty facultyDetails) {
	        try {
	            return ResponseEntity.ok(facultyService.updateFaculty(id, facultyDetails));
	        } catch (RuntimeException e) {
	            return ResponseEntity.notFound().build();
	        }
	    }

	    @DeleteMapping("/deleteFaculty/{id}")
	    public ResponseEntity<Void> deleteFaculty(@PathVariable Long id) {
	        facultyService.deleteFaculty(id);
	        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	    }}
