package com.CMS.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CMS.Entity.Faculty;
import com.CMS.Repository.FacultyRepository;

@Service
public class FacultyService {
	@Autowired
	
    private FacultyRepository facultyRepository;

    public List<Faculty> getAllFaculties() {
        return facultyRepository.findAll();
    }

    public Optional<Faculty> getFacultyById(Long id) {
        return facultyRepository.findById(id);
    }

    public Faculty createFaculty(Faculty faculty) {
        return facultyRepository.save(faculty);
    }

    public Faculty updateFaculty(Long id, Faculty facultyDetails) {
        return facultyRepository.findById(id)
                .map(faculty -> {
                    faculty.setName(facultyDetails.getName());
            
                    return facultyRepository.save(faculty);
                })
                .orElseThrow(() -> new RuntimeException("Faculty not found with id " + id));
    }

    public void deleteFaculty(Long id) {
        facultyRepository.deleteById(id);
    }


}
