package com.example.data_layer.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.data_layer.Entity.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    Optional<Vehicle> findByPlateNumberIgnoreCase(String plateNumber);
}