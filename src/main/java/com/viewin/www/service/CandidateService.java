package com.viewin.www.service;

import java.util.List;

import com.viewin.www.dto.CandidateRequest;
import com.viewin.www.dto.CandidateResponse;
import com.viewin.www.dto.StatusUpdateRequest;
import com.viewin.www.entity.Candidate;
public interface CandidateService {
	//add admin
	CandidateResponse addCandidate(CandidateRequest request,Long adminId);
	
	//update candidate
	CandidateResponse updateCandidate(Long Id,CandidateRequest request,Long adminId);
	
	//update candidate status
	CandidateResponse updateStatus(Long candidateId,StatusUpdateRequest request,Long adminId);
	
	//Delete Candidate
	void deleteCandidate(Long id);
	
	
	//get candidate by id
	Candidate getCandidateById(Long id);
	
	//get all candidates
	List<CandidateResponse> getAllCandidates();
	
	//search candidate
	List<CandidateResponse> searchCandidate(String keyword);
	
	
}
