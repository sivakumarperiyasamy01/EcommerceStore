package com.EcommerceStorefront.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.EcommerceStorefront.model.Userinfo;

@Repository
public interface UserRepo extends JpaRepository<Userinfo, Integer> {

	Optional<Userinfo>findByUsername(String username);

}
