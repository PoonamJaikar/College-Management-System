package com.CMS.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.CMS.Entity.Login;
import com.CMS.Repository.LoginRepository;

@RestController
@RequestMapping("/login")
@CrossOrigin(origins = "*")
public class LoginController {
	
	
	@Autowired
    private LoginRepository loginRepository;

    @PostMapping
    public ResponseEntity<String> login(@RequestBody Login loginDetails) {
        return loginRepository.findByUsername(loginDetails.getUsername())
                .map(login -> {
                    if (login.getPassword().equals(loginDetails.getPassword())) {
                        return ResponseEntity.ok("Login successful");
                    } else {
                        return new ResponseEntity<>("Invalid credentials", HttpStatus.UNAUTHORIZED);
                    }
                })
                .orElse(new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND));
    }

    @PostMapping("/register")
    public Login register(@RequestBody Login login) {
        return loginRepository.save(login);
    }

}
