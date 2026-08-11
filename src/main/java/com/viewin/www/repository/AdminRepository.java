package com.viewin.www.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.viewin.www.entity.Admin;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {

    // Find admin by email
    Optional<Admin> findByEmail(String email);

    // Find admin by phone number
    Optional<Admin> findByPhoneNumber(String phoneNumber);

    // Check whether email already exists
    boolean existsByEmail(String email);

    // Check whether phone number already exists
    boolean existsByPhoneNumber(String phoneNumber);
}