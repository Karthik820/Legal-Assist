package com.legalassist.service.impl;

import com.legalassist.model.Document;
import com.legalassist.model.User;
import com.legalassist.repository.DocumentRepository;
import com.legalassist.service.DocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Service
public class DocumentServiceImpl implements DocumentService {

    @Autowired
    private DocumentRepository documentRepository;

    private static final List<String> DOCUMENT_TYPES = Arrays.asList(
            "WILL_AND_TESTAMENT",
            "POWER_OF_ATTORNEY",
            "RENTAL_AGREEMENT",
            "EMPLOYMENT_CONTRACT",
            "NON_DISCLOSURE_AGREEMENT",
            "COMPLAINT_LETTER"
    );

    @Override
    @Transactional
    public Document createDocument(User user, String title, String documentType, Map<String, String> formData) {
        // Generate document content based on template and form data
        String content = generateDocumentContent(documentType, formData);
        
        // Create and save the document
        Document document = new Document(title, documentType, content, user);
        return documentRepository.save(document);
    }

    @Override
    public Document getDocumentById(Long id) {
        return documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));
    }

    @Override
    public List<Document> getUserDocuments(User user) {
        return documentRepository.findByUserOrderByUpdatedAtDesc(user);
    }

    @Override
    public List<String> getAvailableDocumentTypes() {
        return DOCUMENT_TYPES;
    }

    @Override
    @Transactional
    public Document updateDocument(Long id, String title, String content) {
        Document document = getDocumentById(id);
        document.setTitle(title);
        document.setContent(content);
        return documentRepository.save(document);
    }

    @Override
    @Transactional
    public void deleteDocument(Long id) {
        documentRepository.deleteById(id);
    }
    
    // Generate document content based on template and form data
    private String generateDocumentContent(String documentType, Map<String, String> formData) {
        StringBuilder content = new StringBuilder();
        
        switch (documentType) {
            case "WILL_AND_TESTAMENT":
                content.append("LAST WILL AND TESTAMENT\n\n");
                content.append("I, ").append(formData.getOrDefault("fullName", "[FULL NAME]")).append(", ");
                content.append("residing at ").append(formData.getOrDefault("address", "[ADDRESS]")).append(", ");
                content.append("being of sound mind, declare this to be my Last Will and Testament.\n\n");
                content.append("1. REVOCATION: I revoke all prior wills and codicils.\n\n");
                content.append("2. EXECUTOR: I appoint ").append(formData.getOrDefault("executorName", "[EXECUTOR NAME]")).append(" as Executor of my estate.\n\n");
                content.append("3. BENEFICIARIES: I bequeath my assets as follows:\n");
                content.append(formData.getOrDefault("beneficiaries", "[BENEFICIARY DETAILS]")).append("\n\n");
                content.append("4. ADDITIONAL PROVISIONS:\n");
                content.append(formData.getOrDefault("additionalProvisions", "[ADDITIONAL PROVISIONS]")).append("\n\n");
                content.append("Signed: _________________________ Date: _____________\n\n");
                content.append("Witness 1: _________________________ Date: _____________\n\n");
                content.append("Witness 2: _________________________ Date: _____________\n\n");
                break;
                
            case "POWER_OF_ATTORNEY":
                content.append("POWER OF ATTORNEY\n\n");
                content.append("I, ").append(formData.getOrDefault("principalName", "[PRINCIPAL NAME]")).append(", ");
                content.append("residing at ").append(formData.getOrDefault("principalAddress", "[PRINCIPAL ADDRESS]")).append(", ");
                content.append("hereby appoint ").append(formData.getOrDefault("agentName", "[AGENT NAME]")).append(", ");
                content.append("residing at ").append(formData.getOrDefault("agentAddress", "[AGENT ADDRESS]")).append(", ");
                content.append("as my Attorney-in-Fact (Agent).\n\n");
                content.append("GRANT OF AUTHORITY:\n");
                content.append(formData.getOrDefault("grantedPowers", "[POWERS GRANTED]")).append("\n\n");
                content.append("EFFECTIVE DATE: This Power of Attorney shall become effective on ");
                content.append(formData.getOrDefault("effectiveDate", "[DATE]")).append(".\n\n");
                content.append("TERMINATION: This Power of Attorney shall terminate on ");
                content.append(formData.getOrDefault("terminationCondition", "[TERMINATION CONDITION]")).append(".\n\n");
                content.append("Signed: _________________________ Date: _____________\n\n");
                content.append("Notary Public: _________________________ Date: _____________\n\n");
                break;
                
            case "RENTAL_AGREEMENT":
                content.append("RESIDENTIAL LEASE AGREEMENT\n\n");
                content.append("This Lease Agreement is entered into on ").append(formData.getOrDefault("agreementDate", "[DATE]")).append(", ");
                content.append("between ").append(formData.getOrDefault("landlordName", "[LANDLORD NAME]")).append(" (Landlord) ");
                content.append("and ").append(formData.getOrDefault("tenantName", "[TENANT NAME]")).append(" (Tenant).\n\n");
                content.append("PROPERTY: The Landlord agrees to rent to the Tenant the property located at ");
                content.append(formData.getOrDefault("propertyAddress", "[PROPERTY ADDRESS]")).append(".\n\n");
                content.append("TERM: The lease term begins on ").append(formData.getOrDefault("leaseStart", "[START DATE]"));
                content.append(" and ends on ").append(formData.getOrDefault("leaseEnd", "[END DATE]")).append(".\n\n");
                content.append("RENT: The monthly rent is $").append(formData.getOrDefault("monthlyRent", "[AMOUNT]")).append(".\n\n");
                content.append("SECURITY DEPOSIT: The security deposit is $").append(formData.getOrDefault("securityDeposit", "[AMOUNT]")).append(".\n\n");
                content.append("ADDITIONAL TERMS:\n");
                content.append(formData.getOrDefault("additionalTerms", "[ADDITIONAL TERMS]")).append("\n\n");
                content.append("Landlord Signature: _________________________ Date: _____________\n\n");
                content.append("Tenant Signature: _________________________ Date: _____________\n\n");
                break;
                
            case "EMPLOYMENT_CONTRACT":
                content.append("EMPLOYMENT AGREEMENT\n\n");
                content.append("This Employment Agreement is made between ");
                content.append(formData.getOrDefault("employerName", "[EMPLOYER NAME]")).append(" (Employer) and ");
                content.append(formData.getOrDefault("employeeName", "[EMPLOYEE NAME]")).append(" (Employee).\n\n");
                content.append("POSITION: The Employee is hired for the position of ").append(formData.getOrDefault("position", "[POSITION]")).append(".\n\n");
                content.append("DUTIES: The Employee's duties include: ").append(formData.getOrDefault("duties", "[DUTIES]")).append(".\n\n");
                content.append("COMPENSATION: The Employee will receive $").append(formData.getOrDefault("salary", "[SALARY]"));
                content.append(" per ").append(formData.getOrDefault("payPeriod", "[PAY PERIOD]")).append(".\n\n");
                content.append("BENEFITS: The Employee will receive the following benefits: ");
                content.append(formData.getOrDefault("benefits", "[BENEFITS]")).append(".\n\n");
                content.append("TERM: This agreement begins on ").append(formData.getOrDefault("startDate", "[START DATE]"));
                content.append(" and ").append(formData.getOrDefault("termCondition", "[TERM CONDITION]")).append(".\n\n");
                content.append("Employer Signature: _________________________ Date: _____________\n\n");
                content.append("Employee Signature: _________________________ Date: _____________\n\n");
                break;
                
            default:
                content.append("Document type not supported or template not available.");
        }
        
        return content.toString();
    }
}