package com.CMS.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.CMS.Entity.Faculty;
@Repository
public interface FacultyRepository extends JpaRepository<Faculty, Long>{

}
