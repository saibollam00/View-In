package com.viewin.www.service.impl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.viewin.www.dto.LoginRequest;
import com.viewin.www.dto.RegisterRequest;
import com.viewin.www.entity.Admin;
import com.viewin.www.repository.AdminRepository;
import com.viewin.www.security.JwtService;
import com.viewin.www.service.AdminService;

import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AdminServiceImpl implements AdminService{
	private final AdminRepository adminRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtService jwtService;
	
	public AdminServiceImpl(
			AdminRepository adminRepository,
			PasswordEncoder passwordEncoder,
			JwtService jwtservice) {
		this.adminRepository=adminRepository;
		this.passwordEncoder=passwordEncoder;
		this.jwtService=jwtservice;
	}
	// =========================================================
    // REGISTER ADMIN
    // =========================================================

    @Override
    public Admin register(RegisterRequest request) {

        // Check duplicate email
        if (adminRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        // Check duplicate phone
        if (adminRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new RuntimeException("Phone number already registered");
        }

        // Create Admin
        Admin admin = new Admin();

        admin.setFullName(request.getFullName());
        admin.setPhoneNumber(request.getPhoneNumber());
        admin.setEmail(request.getEmail());

        // NEVER store plain password
        admin.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        return adminRepository.save(admin);
    }

    // =========================================================
    // LOGIN ADMIN
    // =========================================================

    @Override
    public String login(LoginRequest request) {

        // Find admin by email
        Admin admin = adminRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("Invalid email or password"));

        // Check password
        boolean passwordMatches =
                passwordEncoder.matches(
                        request.getPassword(),
                        admin.getPassword()
                );

        if (!passwordMatches) {
            throw new RuntimeException("Invalid email or password");
        }

        // Generate JWT
        return jwtService.generateToken(admin);
    }

    // =========================================================
    // GET ADMIN BY ID
    // =========================================================

    @Override
    @Transactional(readOnly = true)
    public Admin getAdminById(Long id) {

        return adminRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Admin not found with ID: " + id));
    }

    // =========================================================
    // GET ADMIN BY EMAIL
    // =========================================================

    @Override
    @Transactional(readOnly = true)
    public Admin getAdminByEmail(String email) {

        return adminRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Admin not found with email: " + email));
    }

}
