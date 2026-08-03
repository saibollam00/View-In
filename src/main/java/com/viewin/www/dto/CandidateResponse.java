package com.viewin.www.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.viewin.www.enums.CandidateNeed;
import com.viewin.www.enums.CandidateStatus;
import com.viewin.www.enums.ExperienceType;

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

public class CandidateResponse {
	private Long id;
	private String fullName;
	private String email;
	private String phonenumber;
	private String qualification;
	private CandidateNeed need;
	private ExperienceType experience;
	private BigDecimal currentCtc;
	private String referenceName;
	private String referencePhone;
	private CandidateStatus status;
	private String createdBy;
	private String updatedBy;
	private LocalDateTime createAt;
	private LocalDateTime updateAt;
	
	

}
