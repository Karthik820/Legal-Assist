package com.legalassist.service.impl;

import com.legalassist.model.Case;
import com.legalassist.model.CaseUpdate;
import com.legalassist.model.Lawyer;
import com.legalassist.model.User;
import com.legalassist.repository.CaseRepository;
import com.legalassist.repository.CaseUpdateRepository;
import com.legalassist.repository.LawyerRepository;
import com.legalassist.service.CaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

@Service
public class CaseServiceImpl implements CaseService {

    @Autowired
    private CaseRepository caseRepository;

    @Autowired
    private CaseUpdateRepository caseUpdateRepository;

    @Autowired
    private LawyerRepository lawyerRepository;

    private static final List<String> CASE_TYPES = Arrays.asList(
            "FAMILY_LAW",
            "CRIMINAL_DEFENSE",
            "CIVIL_LITIGATION",
            "CORPORATE_LAW",
            "INTELLECTUAL_PROPERTY",
            "REAL_ESTATE",
            "IMMIGRATION",
            "PERSONAL_INJURY"
    );

    @Override
    @Transactional
    public Case createCase(User user, String title, String description, String caseType) {
        Case newCase = new Case(title, description, caseType, user);
        return caseRepository.save(newCase);
    }

    @Override
    public Case getCaseById(Long id) {
        return caseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Case not found"));
    }

    @Override
    public List<Case> getUserCases(User user) {
        return caseRepository.findByUserOrderByUpdatedAtDesc(user);
    }

    @Override
    public List<Case> getLawyerCases(Lawyer lawyer) {
        return caseRepository.findByLawyerOrderByUpdatedAtDesc(lawyer);
    }

    @Override
    @Transactional
    public Case assignLawyerToCase(Long caseId, Long lawyerId) {
        Case caseToUpdate = getCaseById(caseId);
        Lawyer lawyer = lawyerRepository.findById(lawyerId)
                .orElseThrow(() -> new RuntimeException("Lawyer not found"));
        
        caseToUpdate.setLawyer(lawyer);
        caseToUpdate.setStatus("IN_PROGRESS");
        
        // Add case update for lawyer assignment
        CaseUpdate update = new CaseUpdate(
                caseToUpdate, 
                lawyer.getUser(), 
                "Lawyer " + lawyer.getUser().getFullName() + " assigned to the case",
                "STATUS_CHANGE"
        );
        caseUpdateRepository.save(update);
        
        return caseRepository.save(caseToUpdate);
    }

    @Override
    @Transactional
    public Case updateCaseStatus(Long caseId, String status) {
        Case caseToUpdate = getCaseById(caseId);
        
        // Validate status
        if (!status.equals("OPEN") && !status.equals("IN_PROGRESS") && 
            !status.equals("CLOSED") && !status.equals("ON_HOLD")) {
            throw new RuntimeException("Invalid case status");
        }
        
        String oldStatus = caseToUpdate.getStatus();
        caseToUpdate.setStatus(status);
        
        // Add case update for status change
        User updater = caseToUpdate.getLawyer() != null ? caseToUpdate.getLawyer().getUser() : caseToUpdate.getUser();
        CaseUpdate update = new CaseUpdate(
                caseToUpdate,
                updater,
                "Case status changed from " + oldStatus + " to " + status,
                "STATUS_CHANGE"
        );
        caseUpdateRepository.save(update);
        
        return caseRepository.save(caseToUpdate);
    }

    @Override
    @Transactional
    public CaseUpdate addCaseUpdate(Long caseId, User user, String content, String updateType) {
        Case caseToUpdate = getCaseById(caseId);
        
        // Validate update type
        if (!updateType.equals("NOTE") && !updateType.equals("STATUS_CHANGE") && 
            !updateType.equals("DOCUMENT_ADDED")) {
            throw new RuntimeException("Invalid update type");
        }
        
        CaseUpdate update = new CaseUpdate(caseToUpdate, user, content, updateType);
        return caseUpdateRepository.save(update);
    }

    @Override
    public List<CaseUpdate> getCaseUpdates(Long caseId) {
        Case caseEntity = getCaseById(caseId);
        return caseUpdateRepository.findByCaseRefOrderByCreatedAtDesc(caseEntity);
    }

    @Override
    public List<String> getAvailableCaseTypes() {
        return CASE_TYPES;
    }

    @Override
    @Transactional
    public void deleteCase(Long id) {
        caseRepository.deleteById(id);
    }
}