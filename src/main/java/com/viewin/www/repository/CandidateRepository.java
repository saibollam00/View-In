package com.viewin.www.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.viewin.www.entity.Candidate;
import com.viewin.www.enums.CandidateNeed;
import com.viewin.www.enums.CandidateStatus;
import com.viewin.www.enums.ExperienceType;

@Repository
public interface CandidateRepository extends JpaRepository<Candidate, Long> {

    Optional<Candidate> findByEmail(String email);

    Optional<Candidate> findByPhoneNumber(String phoneNumber);

    boolean existsByEmail(String email);

    boolean existsByPhoneNumber(String phoneNumber);

    List<Candidate> findByStatus(CandidateStatus status);

    List<Candidate> findByNeed(CandidateNeed need);

    List<Candidate> findByExperience(ExperienceType experience);

    List<Candidate> findByFullNameContainingIgnoreCase(String fullName);

    List<Candidate> findByEmailContainingIgnoreCase(String email);

    List<Candidate> findByFullNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
            String fullName,
            String email);

}