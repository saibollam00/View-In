package com.viewin.www.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.viewin.www.entity.Admin;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {
	// login using email
	Optional<Admin> findByEmail(String email);

	// login using phone number
	Optional<Admin> findByPhonenumber(String phonenumber);

	// check if email already exists

	boolean existsByEmail(String email);

	// check if phone number exists

	boolean existsByphonenumber(String phonenumber);
	

}
