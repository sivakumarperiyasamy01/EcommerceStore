package com.EcommerceStorefront.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class Userinfo {

	
    @jakarta.persistence.Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int Id;
	private String username;
	private String password;

	public Userinfo(int id, String username, String password) {

		Id = id;
		this.username = username;
		this.password = password;
	}

	public Userinfo() {

	}

	public int getId() {
		return Id;
	}

	public void setId(int id) {
		Id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

}
