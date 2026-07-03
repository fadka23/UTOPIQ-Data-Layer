package com.example.data_layer.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.data_layer.Entity.CreditApplication;

@Repository
public interface CreditApplicationRepository extends JpaRepository<CreditApplication, Long> {
    List<CreditApplication> findByCustomerId(Long customerId);

    @Query("""
            select creditApplication
            from CreditApplication creditApplication
            join fetch creditApplication.customer
            join fetch creditApplication.vehicle
            """)
    List<CreditApplication> findAllWithCustomerAndVehicle();

    @Query("""
            select creditApplication
            from CreditApplication creditApplication
            join fetch creditApplication.customer
            join fetch creditApplication.vehicle
            where creditApplication.status = :status
            """)
    List<CreditApplication> findByStatusWithCustomerAndVehicle(String status);
}