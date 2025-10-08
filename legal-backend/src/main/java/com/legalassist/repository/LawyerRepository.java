package com.legalassist.repository;

import com.legalassist.model.Lawyer;
import com.legalassist.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LawyerRepository extends JpaRepository<Lawyer, Long> {
    Optional<Lawyer> findByUser(User user);
    List<Lawyer> findByIsAvailableTrue();
    List<Lawyer> findBySpecialization(String specialization);
}