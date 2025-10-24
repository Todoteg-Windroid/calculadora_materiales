package com.todoteg.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.todoteg.entity.Calculation;

public interface CalculationRepository extends JpaRepository<Calculation, Long> {
    List<Calculation> findAllByOrderByCreatedAtDesc();
}