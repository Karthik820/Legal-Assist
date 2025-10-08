package com.legalassist.service.impl;

import com.legalassist.model.Consultation;
import com.legalassist.model.Lawyer;
import com.legalassist.model.User;
import com.legalassist.repository.ConsultationRepository;
import com.legalassist.repository.LawyerRepository;
import com.legalassist.service.LawyerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class LawyerServiceImpl implements LawyerService {

    @Autowired
    private LawyerRepository lawyerRepository;

    @Autowired
    private ConsultationRepository consultationRepository;

    @Override
    @Transactional
    public Lawyer registerLawyer(User user, String bio, String specialization, Integer yearsOfExperience, Double hourlyRate) {
        Lawyer lawyer = new Lawyer(user, bio, specialization, yearsOfExperience, hourlyRate);
        return lawyerRepository.save(lawyer);
    }

    @Override
    public Lawyer getLawyerById(Long id) {
        return lawyerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lawyer not found"));
    }

    @Override
    public Lawyer getLawyerByUser(User user) {
        return lawyerRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Lawyer profile not found for this user"));
    }

    @Override
    public List<Lawyer> getAllAvailableLawyers() {
        return lawyerRepository.findByIsAvailableTrue();
    }

    @Override
    public List<Lawyer> getLawyersBySpecialization(String specialization) {
        return lawyerRepository.findBySpecialization(specialization);
    }

    @Override
    @Transactional
    public Lawyer updateLawyerProfile(Long id, String bio, String specialization, Integer yearsOfExperience, Double hourlyRate) {
        Lawyer lawyer = getLawyerById(id);
        lawyer.setBio(bio);
        lawyer.setSpecialization(specialization);
        lawyer.setYearsOfExperience(yearsOfExperience);
        lawyer.setHourlyRate(hourlyRate);
        return lawyerRepository.save(lawyer);
    }

    @Override
    @Transactional
    public void updateLawyerAvailability(Long id, Boolean isAvailable) {
        Lawyer lawyer = getLawyerById(id);
        lawyer.setIsAvailable(isAvailable);
        lawyerRepository.save(lawyer);
    }

    @Override
    @Transactional
    public Consultation scheduleConsultation(User user, Long lawyerId, String title, String description, 
                                           LocalDateTime scheduledTime, Integer durationMinutes) {
        Lawyer lawyer = getLawyerById(lawyerId);
        
        // Check if lawyer is available
        if (!lawyer.getIsAvailable()) {
            throw new RuntimeException("Lawyer is not available for consultations");
        }
        
        // Check for scheduling conflicts
        LocalDateTime endTime = scheduledTime.plusMinutes(durationMinutes);
        List<Consultation> existingConsultations = consultationRepository.findByLawyerOrderByScheduledTimeDesc(lawyer);
        
        for (Consultation existing : existingConsultations) {
            LocalDateTime existingStart = existing.getScheduledTime();
            LocalDateTime existingEnd = existingStart.plusMinutes(existing.getDurationMinutes());
            
            // Check if there's an overlap
            if (!(endTime.isBefore(existingStart) || scheduledTime.isAfter(existingEnd))) {
                if (!existing.getStatus().equals("CANCELLED")) {
                    throw new RuntimeException("Lawyer has a scheduling conflict at the requested time");
                }
            }
        }
        
        Consultation consultation = new Consultation(user, lawyer, title, description, scheduledTime, durationMinutes);
        return consultationRepository.save(consultation);
    }

    @Override
    public Consultation getConsultationById(Long id) {
        return consultationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consultation not found"));
    }

    @Override
    public List<Consultation> getUserConsultations(User user) {
        return consultationRepository.findByUserOrderByScheduledTimeDesc(user);
    }

    @Override
    public List<Consultation> getLawyerConsultations(Lawyer lawyer) {
        return consultationRepository.findByLawyerOrderByScheduledTimeDesc(lawyer);
    }

    @Override
    @Transactional
    public Consultation updateConsultationStatus(Long id, String status) {
        Consultation consultation = getConsultationById(id);
        
        // Validate status
        if (!status.equals("PENDING") && !status.equals("CONFIRMED") && 
            !status.equals("COMPLETED") && !status.equals("CANCELLED")) {
            throw new RuntimeException("Invalid consultation status");
        }
        
        consultation.setStatus(status);
        return consultationRepository.save(consultation);
    }

    @Override
    @Transactional
    public void cancelConsultation(Long id) {
        Consultation consultation = getConsultationById(id);
        consultation.setStatus("CANCELLED");
        consultationRepository.save(consultation);
    }
}