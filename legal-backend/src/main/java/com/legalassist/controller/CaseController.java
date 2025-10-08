package com.legalassist.controller;

import com.legalassist.model.Case;
import com.legalassist.model.CaseUpdate;
import com.legalassist.model.Lawyer;
import com.legalassist.model.User;
import com.legalassist.payload.request.CaseRequest;
import com.legalassist.payload.request.CaseUpdateRequest;
import com.legalassist.payload.response.CaseResponse;
import com.legalassist.payload.response.CaseUpdateResponse;
import com.legalassist.payload.response.MessageResponse;
import com.legalassist.security.services.UserDetailsImpl;
import com.legalassist.service.CaseService;
import com.legalassist.service.LawyerService;
import com.legalassist.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/cases")
public class CaseController {

    @Autowired
    private CaseService caseService;

    @Autowired
    private UserService userService;
    
    @Autowired
    private LawyerService lawyerService;

    @GetMapping("/types")
    public ResponseEntity<?> getCaseTypes() {
        List<String> caseTypes = caseService.getAvailableCaseTypes();
        return ResponseEntity.ok(caseTypes);
    }

    @PostMapping
    @PreAuthorize("hasRole('USER') or hasRole('LAWYER') or hasRole('ADMIN')")
    public ResponseEntity<?> createCase(@Valid @RequestBody CaseRequest caseRequest) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        User user = userService.getUserById(userDetails.getId());

        Case newCase = caseService.createCase(
                user,
                caseRequest.getTitle(),
                caseRequest.getDescription(),
                caseRequest.getCaseType()
        );

        return ResponseEntity.ok(new CaseResponse(newCase));
    }

    @GetMapping
    @PreAuthorize("hasRole('USER') or hasRole('LAWYER') or hasRole('ADMIN')")
    public ResponseEntity<?> getUserCases() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        User user = userService.getUserById(userDetails.getId());

        List<Case> cases = caseService.getUserCases(user);
        List<CaseResponse> caseResponses = cases.stream()
                .map(CaseResponse::new)
                .collect(Collectors.toList());

        return ResponseEntity.ok(caseResponses);
    }

    @GetMapping("/lawyer")
    @PreAuthorize("hasRole('LAWYER')")
    public ResponseEntity<?> getLawyerCases() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        User user = userService.getUserById(userDetails.getId());

        // Get lawyer profile for the user
        Lawyer lawyer = lawyerService.getLawyerByUser(user);
        if (lawyer == null) {
            return ResponseEntity.badRequest().body(new MessageResponse("User is not a lawyer"));
        }

        List<Case> cases = caseService.getLawyerCases(lawyer);
        List<CaseResponse> caseResponses = cases.stream()
                .map(CaseResponse::new)
                .collect(Collectors.toList());

        return ResponseEntity.ok(caseResponses);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('LAWYER') or hasRole('ADMIN')")
    public ResponseEntity<?> getCaseById(@PathVariable Long id) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        User user = userService.getUserById(userDetails.getId());

        Case caseEntity = caseService.getCaseById(id);

        // Check if user is authorized to view this case
        Lawyer lawyer = lawyerService.getLawyerByUser(user);
        boolean isAuthorized = caseEntity.getUser().getId().equals(user.getId()) ||
                (lawyer != null && caseEntity.getLawyer() != null && 
                caseEntity.getLawyer().getId().equals(lawyer.getId())) ||
                userDetails.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        if (!isAuthorized) {
            return ResponseEntity.status(403).body(new MessageResponse("Not authorized to view this case"));
        }

        return ResponseEntity.ok(new CaseResponse(caseEntity));
    }

    @PutMapping("/{id}/assign/{lawyerId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> assignLawyerToCase(@PathVariable Long id, @PathVariable Long lawyerId) {
        Case updatedCase = caseService.assignLawyerToCase(id, lawyerId);
        return ResponseEntity.ok(new CaseResponse(updatedCase));
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('LAWYER') or hasRole('ADMIN')")
    public ResponseEntity<?> updateCaseStatus(@PathVariable Long id, @RequestParam String status) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        User user = userService.getUserById(userDetails.getId());

        Case caseEntity = caseService.getCaseById(id);

        // Check if user is authorized to update this case
        Lawyer lawyer = lawyerService.getLawyerByUser(user);
        boolean isAuthorized = (lawyer != null && caseEntity.getLawyer() != null && 
                caseEntity.getLawyer().getId().equals(lawyer.getId())) ||
                userDetails.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        if (!isAuthorized) {
            return ResponseEntity.status(403).body(new MessageResponse("Not authorized to update this case"));
        }

        Case updatedCase = caseService.updateCaseStatus(id, status);
        return ResponseEntity.ok(new CaseResponse(updatedCase));
    }

    @PostMapping("/{id}/updates")
    @PreAuthorize("hasRole('USER') or hasRole('LAWYER') or hasRole('ADMIN')")
    public ResponseEntity<?> addCaseUpdate(@PathVariable Long id, 
                                          @Valid @RequestBody CaseUpdateRequest updateRequest) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        User user = userService.getUserById(userDetails.getId());

        Case caseEntity = caseService.getCaseById(id);

        // Check if user is authorized to update this case
        Lawyer lawyer = lawyerService.getLawyerByUser(user);
        boolean isAuthorized = caseEntity.getUser().getId().equals(user.getId()) ||
                (lawyer != null && caseEntity.getLawyer() != null && 
                caseEntity.getLawyer().getId().equals(lawyer.getId())) ||
                userDetails.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        if (!isAuthorized) {
            return ResponseEntity.status(403).body(new MessageResponse("Not authorized to update this case"));
        }

        CaseUpdate caseUpdate = caseService.addCaseUpdate(
                id, 
                user, 
                updateRequest.getContent(), 
                updateRequest.getUpdateType()
        );

        return ResponseEntity.ok(new CaseUpdateResponse(caseUpdate));
    }

    @GetMapping("/{id}/updates")
    @PreAuthorize("hasRole('USER') or hasRole('LAWYER') or hasRole('ADMIN')")
    public ResponseEntity<?> getCaseUpdates(@PathVariable Long id) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        User user = userService.getUserById(userDetails.getId());

        Case caseEntity = caseService.getCaseById(id);

        // Check if user is authorized to view this case
        Lawyer lawyer = lawyerService.getLawyerByUser(user);
        boolean isAuthorized = caseEntity.getUser().getId().equals(user.getId()) ||
                (lawyer != null && caseEntity.getLawyer() != null && 
                caseEntity.getLawyer().getId().equals(lawyer.getId())) ||
                userDetails.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        if (!isAuthorized) {
            return ResponseEntity.status(403).body(new MessageResponse("Not authorized to view this case"));
        }

        List<CaseUpdate> updates = caseService.getCaseUpdates(id);
        List<CaseUpdateResponse> updateResponses = updates.stream()
                .map(CaseUpdateResponse::new)
                .collect(Collectors.toList());

        return ResponseEntity.ok(updateResponses);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteCase(@PathVariable Long id) {
        caseService.deleteCase(id);
        return ResponseEntity.ok(new MessageResponse("Case deleted successfully"));
    }
}