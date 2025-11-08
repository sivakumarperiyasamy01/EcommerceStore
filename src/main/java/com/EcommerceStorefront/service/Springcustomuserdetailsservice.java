package com.EcommerceStorefront.service;

import java.util.ArrayList;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.EcommerceStorefront.model.Userinfo;
import com.EcommerceStorefront.repo.UserRepo;

public class Springcustomuserdetailsservice implements UserDetailsService {

	@Autowired
	UserRepo userrepo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

		// Find user by username, throw exception if not found
		Userinfo user = userrepo.findByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException("User not found"));

		// Return Spring Security User object
		return new org.springframework.security.core.userdetails.User(user.getUsername(), // username
				user.getPassword(), // password (encrypted)
				new ArrayList<>() // authorities (empty if not using roles)
		);

	}

}