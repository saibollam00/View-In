package com.viewin.www.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.viewin.www.entity.Candidate;
import com.viewin.www.entity.StatusHistory;

public interface StatusHistoryRepository extends JpaRepository<StatusHistory, Long> {

	List<StatusHistory> findByCandidate(Candidate candidate);

	List<StatusHistory> findByCandidateId(long candidateId);

}
