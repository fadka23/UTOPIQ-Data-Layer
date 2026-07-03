package com.example.data_layer.dao;

import java.util.List;
import java.util.Optional;

import com.example.data_layer.Entity.Customer;

public interface CustomerDAO {
    List<Customer> findAll();
    Optional<Customer> findById(Long id);
    Customer save(Customer customer);
    void delete(Customer customer);
}