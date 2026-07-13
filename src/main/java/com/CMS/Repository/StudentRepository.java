package com.CMS.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.CMS.Entity.Student;


@Repository
public interface StudentRepository extends JpaRepository<Student, Long>{

}
