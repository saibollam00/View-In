package com.viewin.www.service;

import com.viewin.www.dto.LoginRequest;
import com.viewin.www.dto.RegisterRequest;
import com.viewin.www.entity.Admin;

public interface AdminService {
	//register new  Admin
	Admin register(RegisterRequest request);
	//Login in Request
	String login(LoginRequest request);
	//get admin by id
	Admin getAdminById(Long id);
	//get admin by email
	Admin getAdminByEmail(String email);

}
