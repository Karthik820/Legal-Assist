package com.legalassist.controller;

import com.legalassist.model.Consultation;
import com.legalassist.model.Lawyer;
import com.legalassist.model.User;
import com.legalassist.payload.request.ConsultationRequest;
import com.legalassist.payload.request.LawyerProfileRequest;
import com.legalassist.payload.response.ConsultationResponse;
import com.legalassist.payload.response.LawyerResponse;
import com.legalassist.payload.response.MessageResponse;
import com.legalassist.repository.UserRepository;
import com.legalassist.service.LawyerService;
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
@RequestMapping("/api/lawyers")
public class LawyerController {

    @Autowired
    private LawyerService lawyerService;

    @Autowired
    private UserRepository userRepository;

    private User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @PostMapping("/register")
    @PreAuthorize("hasRole('LAWYER')")
    public ResponseEntity<?> registerLawyerProfile(@Valid @RequestBody LawyerProfileRequest profileRequest) {
        User currentUser = getCurrentUser();
        
        Lawyer lawyer = lawyerService.registerLawyer(
                currentUser,
                profileRequest.getBio(),
                profileRequest.getSpecialization(),
                profileRequest.getYearsOfExperience(),
                profileRequest.getHourlyRate()
        );
        
        LawyerResponse response = new LawyerResponse(
                lawyer.getId(),
                lawyer.getUser().getId(),
                lawyer.getUser().getUsername(),
                lawyer.getUser().getFullName(),
                lawyer.getUser().getEmail(),
                lawyer.getBio(),
                lawyer.getSpecialization(),
                lawyer.getYearsOfExperience(),
                lawyer.getHourlyRate(),
                lawyer.getIsAvailable()
        );
        
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<?> getAllAvailableLawyers() {
        List<Lawyer> lawyers = lawyerService.getAllAvailableLawyers();
        
        List<LawyerResponse> responses = lawyers.stream()
                .map(lawyer -> new LawyerResponse(
                        lawyer.getId(),
                        lawyer.getUser().getId(),
                        lawyer.getUser().getUsername(),
                        lawyer.getUser().getFullName(),
                        lawyer.getUser().getEmail(),
                        lawyer.getBio(),
                        lawyer.getSpecialization(),
                        lawyer.getYearsOfExperience(),
                        lawyer.getHourlyRate(),
                        lawyer.getIsAvailable()
                ))
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/specialization/{specialization}")
    public ResponseEntity<?> getLawyersBySpecialization(@PathVariable String specialization) {
        List<Lawyer> lawyers = lawyerService.getLawyersBySpecialization(specialization);
        
        List<LawyerResponse> responses = lawyers.stream()
                .map(lawyer -> new LawyerResponse(
                        lawyer.getId(),
                        lawyer.getUser().getId(),
                        lawyer.getUser().getUsername(),
                        lawyer.getUser().getFullName(),
                        lawyer.getUser().getEmail(),
                        lawyer.getBio(),
                        lawyer.getSpecialization(),
                        lawyer.getYearsOfExperience(),
                        lawyer.getHourlyRate(),
                        lawyer.getIsAvailable()
                ))
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getLawyerById(@PathVariable Long id) {
        Lawyer lawyer = lawyerService.getLawyerById(id);
        
        LawyerResponse response = new LawyerResponse(
                lawyer.getId(),
                lawyer.getUser().getId(),
                lawyer.getUser().getUsername(),
                lawyer.getUser().getFullName(),
                lawyer.getUser().getEmail(),
                lawyer.getBio(),
                lawyer.getSpecialization(),
                lawyer.getYearsOfExperience(),
                lawyer.getHourlyRate(),
                lawyer.getIsAvailable()
        );
        
        return ResponseEntity.ok(response);
    }

    @GetMapping("/profile")
    @PreAuthorize("hasRole('LAWYER')")
    public ResponseEntity<?> getMyLawyerProfile() {
        User currentUser = getCurrentUser();
        Lawyer lawyer = lawyerService.getLawyerByUser(currentUser);
        
        LawyerResponse response = new LawyerResponse(
                lawyer.getId(),
                lawyer.getUser().getId(),
                lawyer.getUser().getUsername(),
                lawyer.getUser().getFullName(),
                lawyer.getUser().getEmail(),
                lawyer.getBio(),
                lawyer.getSpecialization(),
                lawyer.getYearsOfExperience(),
                lawyer.getHourlyRate(),
                lawyer.getIsAvailable()
        );
        
        return ResponseEntity.ok(response);
    }

    @PutMapping("/profile")
    @PreAuthorize("hasRole('LAWYER')")
    public ResponseEntity<?> updateLawyerProfile(@Valid @RequestBody LawyerProfileRequest profileRequest) {
        User currentUser = getCurrentUser();
        Lawyer lawyer = lawyerService.getLawyerByUser(currentUser);
        
        Lawyer updatedLawyer = lawyerService.updateLawyerProfile(
                lawyer.getId(),
                profileRequest.getBio(),
                profileRequest.getSpecialization(),
                profileRequest.getYearsOfExperience(),
                profileRequest.getHourlyRate()
        );
        
        LawyerResponse response = new LawyerResponse(
                updatedLawyer.getId(),
                updatedLawyer.getUser().getId(),
                updatedLawyer.getUser().getUsername(),
                updatedLawyer.getUser().getFullName(),
                updatedLawyer.getUser().getEmail(),
                updatedLawyer.getBio(),
                updatedLawyer.getSpecialization(),
                updatedLawyer.getYearsOfExperience(),
                updatedLawyer.getHourlyRate(),
                updatedLawyer.getIsAvailable()
        );
        
        return ResponseEntity.ok(response);
    }

    @PutMapping("/availability/{available}")
    @PreAuthorize("hasRole('LAWYER')")
    public ResponseEntity<?> updateAvailability(@PathVariable Boolean available) {
        User currentUser = getCurrentUser();
        Lawyer lawyer = lawyerService.getLawyerByUser(currentUser);
        
        lawyerService.updateLawyerAvailability(lawyer.getId(), available);
        return ResponseEntity.ok(new MessageResponse("Availability updated successfully"));
    }

    @PostMapping("/consultations")
    @PreAuthorize("hasRole('USER') or hasRole('LAWYER') or hasRole('ADMIN')")
    public ResponseEntity<?> scheduleConsultation(@Valid @RequestBody ConsultationRequest consultationRequest) {
        User currentUser = getCurrentUser();
        
        Consultation consultation = lawyerService.scheduleConsultation(
                currentUser,
                consultationRequest.getLawyerId(),
                consultationRequest.getTitle(),
                consultationRequest.getDescription(),
                consultationRequest.getScheduledTime(),
                consultationRequest.getDurationMinutes()
        );
        
        ConsultationResponse response = new ConsultationResponse(
                consultation.getId(),
                consultation.getUser().getId(),
                consultation.getUser().getFullName(),
                consultation.getLawyer().getId(),
                consultation.getLawyer().getUser().getFullName(),
                consultation.getTitle(),
                consultation.getDescription(),
                consultation.getScheduledTime(),
                consultation.getDurationMinutes(),
                consultation.getStatus(),
                consultation.getCreatedAt(),
                consultation.getUpdatedAt()
        );
        
        return ResponseEntity.ok(response);
    }

    @GetMapping("/consultations")
    @PreAuthorize("hasRole('USER') or hasRole('LAWYER') or hasRole('ADMIN')")
    public ResponseEntity<?> getUserConsultations() {
        User currentUser = getCurrentUser();
        List<Consultation> consultations = lawyerService.getUserConsultations(currentUser);
        
        List<ConsultationResponse> responses = consultations.stream()
                .map(consultation -> new ConsultationResponse(
                        consultation.getId(),
                        consultation.getUser().getId(),
                        consultation.getUser().getFullName(),
                        consultation.getLawyer().getId(),
                        consultation.getLawyer().getUser().getFullName(),
                        consultation.getTitle(),
                        consultation.getDescription(),
                        consultation.getScheduledTime(),
                        consultation.getDurationMinutes(),
                        consultation.getStatus(),
                        consultation.getCreatedAt(),
                        consultation.getUpdatedAt()
                ))
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/my-consultations")
    @PreAuthorize("hasRole('LAWYER')")
    public ResponseEntity<?> getLawyerConsultations() {
        User currentUser = getCurrentUser();
        Lawyer lawyer = lawyerService.getLawyerByUser(currentUser);
        List<Consultation> consultations = lawyerService.getLawyerConsultations(lawyer);
        
        List<ConsultationResponse> responses = consultations.stream()
                .map(consultation -> new ConsultationResponse(
                        consultation.getId(),
                        consultation.getUser().getId(),
                        consultation.getUser().getFullName(),
                        consultation.getLawyer().getId(),
                        consultation.getLawyer().getUser().getFullName(),
                        consultation.getTitle(),
                        consultation.getDescription(),
                        consultation.getScheduledTime(),
                        consultation.getDurationMinutes(),
                        consultation.getStatus(),
                        consultation.getCreatedAt(),
                        consultation.getUpdatedAt()
                ))
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(responses);
    }

    @PutMapping("/consultations/{id}/status/{status}")
    @PreAuthorize("hasRole('LAWYER') or hasRole('ADMIN')")
    public ResponseEntity<?> updateConsultationStatus(@PathVariable Long id, @PathVariable String status) {
        Consultation consultation = lawyerService.updateConsultationStatus(id, status);
        
        ConsultationResponse response = new ConsultationResponse(
                consultation.getId(),
                consultation.getUser().getId(),
                consultation.getUser().getFullName(),
                consultation.getLawyer().getId(),
                consultation.getLawyer().getUser().getFullName(),
                consultation.getTitle(),
                consultation.getDescription(),
                consultation.getScheduledTime(),
                consultation.getDurationMinutes(),
                consultation.getStatus(),
                consultation.getCreatedAt(),
                consultation.getUpdatedAt()
        );
        
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/consultations/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('LAWYER') or hasRole('ADMIN')")
    public ResponseEntity<?> cancelConsultation(@PathVariable Long id) {
        lawyerService.cancelConsultation(id);
        return ResponseEntity.ok(new MessageResponse("Consultation cancelled successfully"));
    }
}