package com.viewin.www.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.viewin.www.enums.CandidateNeed;
import com.viewin.www.enums.CandidateStatus;
import com.viewin.www.enums.ExperienceType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "candidates")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Candidate {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@NotBlank(message = "fullname is required")
	@Column(name = "full_name", nullable = false, length = 100)
	private String fullName;

	@NotBlank(message = "email is required")
	@Email(message = "Invalid email")
	@Column(nullable = false, unique = true, length = 100)
	private String email;

	@NotBlank(message = "phonenumber is require")
	@Pattern(regexp = "^[6-9]\\d{9}", message = "phone number must contain 10 digits")
	@Column(nullable = false, unique = true, length = 15)
	private String phonenumber;

	@Column(length = 100)
	private String qualification;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private CandidateNeed need;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private ExperienceType experience;

	@Column(name = "current_ctc", precision = 10, scale = 2)
	private BigDecimal currentctc;

	@Column(name = "reference_name", length = 100)
	private String referencename;

	@Column(name = "reference_number", length = 15)
	private String referencenumber;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	@Builder.Default
	private CandidateStatus status = CandidateStatus.DISCUSSION_COMPLETED;

	/*
	 * Admin who created the candidate
	 */
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "created_by")
	private Admin createdBy;

	/*
	 * Admin who last updated the candidate
	 */
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "updated_by")
	private Admin updatedBy;

	@Column(name = "created_at", updatable = false)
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
