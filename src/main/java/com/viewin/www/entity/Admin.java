package com.viewin.www.entity;

import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "admins")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Admin {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@NotBlank(message = "Full name is Required")
	@Column(name = "full_name", nullable = false, length = 100)

	private String fullname;

	@NotBlank(message = "phone number is required")
	@Pattern(regexp = "^[6-9]\\d{9}$", message = "phone must contain 10 digits")

	private String phonenumber;

	@NotBlank(message = "Email is required")
	@Column(nullable = false, unique = true, length = 100)

	private String email;

	@NotBlank(message = " password is required")
	@Column(nullable = false, length = 225)

	private String password;

	@Column(name = "craeted_at", updatable = false)
	private LocalDateTime createdAt;

	@Column(name = "updated_at")
	private LocalDateTime updatedAt;

	@PrePersist
	public void onCreate() {
		createdAt = LocalDateTime.now();
		updatedAt = LocalDateTime.now();
	}

	@PreUpdate
	public void onUpdate() {
		updatedAt = LocalDateTime.now();
	}

}
