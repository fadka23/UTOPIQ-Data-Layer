package com.example.data_layer.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.data_layer.Entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}