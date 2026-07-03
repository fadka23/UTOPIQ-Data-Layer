package com.example.data_layer.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.example.data_layer.Entity.Customer;

@RepositoryRestResource(path = "pelanggan")
public interface CustomerRepository extends JpaRepository<Customer, Long> {
}