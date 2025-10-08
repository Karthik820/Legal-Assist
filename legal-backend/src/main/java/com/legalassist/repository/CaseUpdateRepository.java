package com.legalassist.repository;

import com.legalassist.model.Case;
import com.legalassist.model.CaseUpdate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CaseUpdateRepository extends JpaRepository<CaseUpdate, Long> {
    List<CaseUpdate> findByCaseRefOrderByCreatedAtDesc(Case caseRef);
}