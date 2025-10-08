package com.legalassist.payload.response;

import com.legalassist.model.CaseUpdate;
import java.time.LocalDateTime;

public class CaseUpdateResponse {
    private Long id;
    private Long caseId;
    private Long userId;
    private String userName;
    private String content;
    private String updateType;
    private LocalDateTime createdAt;

    public CaseUpdateResponse(CaseUpdate caseUpdate) {
        this.id = caseUpdate.getId();
        this.caseId = caseUpdate.getCaseRef().getId();
        this.userId = caseUpdate.getUser().getId();
        this.userName = caseUpdate.getUser().getUsername();
        this.content = caseUpdate.getContent();
        this.updateType = caseUpdate.getUpdateType();
        this.createdAt = caseUpdate.getCreatedAt();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCaseId() {
        return caseId;
    }

    public void setCaseId(Long caseId) {
        this.caseId = caseId;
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

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getUpdateType() {
        return updateType;
    }

    public void setUpdateType(String updateType) {
        this.updateType = updateType;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}