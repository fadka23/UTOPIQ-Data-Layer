package com.example.data_layer.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.data_layer.Entity.CreditApplication;

@Repository
public interface CreditApplicationRepository extends JpaRepository<CreditApplication, Long> {
    List<CreditApplication> findByCustomerId(Long customerId);
    List<CreditApplication> findByStatusIgnoreCase(String status);
}