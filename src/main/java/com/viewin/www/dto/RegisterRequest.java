package com.viewin.www.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequest {
	@NotBlank(message = "Full name required")
	private String fullName;

	@NotBlank(message = "phone number required")
	@Pattern(regexp = "^[6-9]\\d{9}$", message = "phone number must be contain 10 didgits")
	private String phoneNumber;

	@NotBlank(message = "email is required")
	@Email(message = "Invalid Email")
	private String email;

	@NotBlank(message = "password required")
	private String password;

}
