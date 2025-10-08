package com.legalassist.payload.response;

import com.legalassist.model.Case;
import java.time.LocalDateTime;

public class CaseResponse {
    private Long id;
    private String title;
    private String description;
    private String caseType;
    private String status;
    private Long userId;
    private String userName;
    private Long lawyerId;
    private String lawyerName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public CaseResponse(Case caseEntity) {
        this.id = caseEntity.getId();
        this.title = caseEntity.getTitle();
        this.description = caseEntity.getDescription();
        this.caseType = caseEntity.getCaseType();
        this.status = caseEntity.getStatus();
        this.userId = caseEntity.getUser().getId();
        this.userName = caseEntity.getUser().getUsername();
        
        if (caseEntity.getLawyer() != null) {
            this.lawyerId = caseEntity.getLawyer().getId();
            this.lawyerName = caseEntity.getLawyer().getUser().getFullName();
        }
        
        this.createdAt = caseEntity.getCreatedAt();
        this.updatedAt = caseEntity.getUpdatedAt();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCaseType() {
        return caseType;
    }

    public void setCaseType(String caseType) {
        this.caseType = caseType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public Long getLawyerId() {
        return lawyerId;
    }

    public void setLawyerId(Long lawyerId) {
        this.lawyerId = lawyerId;
    }

    public String getLawyerName() {
        return lawyerName;
    }

    public void setLawyerName(String lawyerName) {
        this.lawyerName = lawyerName;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}