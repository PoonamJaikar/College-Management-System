package com.CMS.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CMS.Entity.Login;
import com.CMS.Repository.LoginRepository;

@Service
public class LoginService {
	
	@Autowired
    private LoginRepository loginRepository;

    public List<Login> getAllLogins() {
        return loginRepository.findAll();
    }

    public Optional<Login> getLoginById(Long id) {
        return loginRepository.findById(id);
    }

    public Login createLogin(Login login) {
        return loginRepository.save(login);
    }

    public Login updateLogin(Long id, Login loginDetails) {
        return loginRepository.findById(id)
                .map(login -> {
                    login.setUsername(loginDetails.getUsername());
                    login.setPassword(loginDetails.getPassword());
                    return loginRepository.save(login);
                })
                .orElseThrow(() -> new RuntimeException("Login not found with id " + id));
    }

    public void deleteLogin(Long id) {
        loginRepository.deleteById(id);
    }
	

}
