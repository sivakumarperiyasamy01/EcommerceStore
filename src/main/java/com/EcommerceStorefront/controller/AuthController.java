package com.EcommerceStorefront.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


import com.EcommerceStorefront.model.Userinfo;
import com.EcommerceStorefront.repo.UserRepo;

@RestController
public class AuthController {

	@Autowired
	private UserRepo userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;


	 @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody Userinfo user) {
		 
        // Check if username already exists
		 if (userRepository.findByUsername(user.getUsername()).isPresent()) {
			    return ResponseEntity.badRequest().body("Username already exists");
			}


        // Encode the password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);

        return ResponseEntity.ok("User registered successfully!");
    }

	 
	@GetMapping("/success")
	public String success() {
		return "Login successful!";
	}

}
