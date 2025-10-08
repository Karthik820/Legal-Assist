package com.legalassist.service;

import com.legalassist.model.Consultation;
import com.legalassist.model.Lawyer;
import com.legalassist.model.User;

import java.time.LocalDateTime;
import java.util.List;

public interface LawyerService {
    Lawyer registerLawyer(User user, String bio, String specialization, Integer yearsOfExperience, Double hourlyRate);
    Lawyer getLawyerById(Long id);
    Lawyer getLawyerByUser(User user);
    List<Lawyer> getAllAvailableLawyers();
    List<Lawyer> getLawyersBySpecialization(String specialization);
    Lawyer updateLawyerProfile(Long id, String bio, String specialization, Integer yearsOfExperience, Double hourlyRate);
    void updateLawyerAvailability(Long id, Boolean isAvailable);
    
    Consultation scheduleConsultation(User user, Long lawyerId, String title, String description, 
                                     LocalDateTime scheduledTime, Integer durationMinutes);
    Consultation getConsultationById(Long id);
    List<Consultation> getUserConsultations(User user);
    List<Consultation> getLawyerConsultations(Lawyer lawyer);
    Consultation updateConsultationStatus(Long id, String status);
    void cancelConsultation(Long id);
}