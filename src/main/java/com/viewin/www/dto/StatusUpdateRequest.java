package com.viewin.www.dto;

import com.viewin.www.enums.CandidateStatus;

import jakarta.validation.constraints.NotBlank;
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
public class StatusUpdateRequest {
	@NotBlank(message="candidate Status Required")
	private CandidateStatus status;
	private String remarks;
	

}
