package com.viewin.www.dto;

import java.math.BigDecimal;

import com.viewin.www.enums.CandidateNeed;
import com.viewin.www.enums.CandidateStatus;
import com.viewin.www.enums.ExperienceType;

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

public class CandidateRequest {
	@NotBlank(message = "full name required")
	private String fullName;

	@NotBlank(message = "email required")
	@Email
	private String email;

	@NotBlank(message = "phone number required")
	@Pattern(regexp = "^[6-9]\\d{9}$")
	private String phonenumber;

	private String qualification;
	private CandidateNeed need;
	private ExperienceType experience;

	private BigDecimal currentCtc;

	private String referenceName;

	private String referencePhone;

	private CandidateStatus status;

}
