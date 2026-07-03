package com.example.data_layer.dao;

import java.util.List;
import java.util.Optional;

import com.example.data_layer.Entity.Customer;

public interface CustomerDAO {
    List<Customer> findAll();
    List<Customer> findByFullNameBefore(String fullName);
    List<Customer> findByFullNameAfter(String fullName);
    Optional<Customer> findById(Long id);
    Customer save(Customer customer);
}