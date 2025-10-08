package com.legalassist.service;

import com.legalassist.model.Case;
import com.legalassist.model.CaseUpdate;
import com.legalassist.model.Lawyer;
import com.legalassist.model.User;

import java.util.List;

public interface CaseService {
    Case createCase(User user, String title, String description, String caseType);
    Case getCaseById(Long id);
    List<Case> getUserCases(User user);
    List<Case> getLawyerCases(Lawyer lawyer);
    Case assignLawyerToCase(Long caseId, Long lawyerId);
    Case updateCaseStatus(Long caseId, String status);
    CaseUpdate addCaseUpdate(Long caseId, User user, String content, String updateType);
    List<CaseUpdate> getCaseUpdates(Long caseId);
    List<String> getAvailableCaseTypes();
    void deleteCase(Long id);
}