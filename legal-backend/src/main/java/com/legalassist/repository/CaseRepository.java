package com.legalassist.repository;

import com.legalassist.model.Case;
import com.legalassist.model.Lawyer;
import com.legalassist.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CaseRepository extends JpaRepository<Case, Long> {
    List<Case> findByUserOrderByUpdatedAtDesc(User user);
    List<Case> findByLawyerOrderByUpdatedAtDesc(Lawyer lawyer);
    List<Case> findByStatus(String status);
    List<Case> findByCaseType(String caseType);
}