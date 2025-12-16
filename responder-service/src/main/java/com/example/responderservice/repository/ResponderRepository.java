package com.example.responderservice.repository;

import com.example.responderservice.model.Responder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ResponderRepository extends JpaRepository<Responder, Long> {
    List<Responder> findByAvailableTrue();
    @Query("SELECT r FROM Responder r WHERE r.available = true ORDER BY r.id ASC")
    Optional<Responder> findFirstByAvailableTrueOrderByIdAsc();
    Optional<Responder> findFirstByAvailableFalseOrderByIdAsc();
}
