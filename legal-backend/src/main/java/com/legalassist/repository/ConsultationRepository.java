package com.legalassist.repository;

import com.legalassist.model.Consultation;
import com.legalassist.model.Lawyer;
import com.legalassist.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ConsultationRepository extends JpaRepository<Consultation, Long> {
    List<Consultation> findByUserOrderByScheduledTimeDesc(User user);
    List<Consultation> findByLawyerOrderByScheduledTimeDesc(Lawyer lawyer);
    List<Consultation> findByStatus(String status);
    List<Consultation> findByScheduledTimeBetween(LocalDateTime start, LocalDateTime end);
}