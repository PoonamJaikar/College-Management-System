package com.CMS.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.CMS.Entity.Login;

public interface LoginRepository extends JpaRepository<Login, Long>{
	
	Optional<Login> findByUsername(String username);


}
