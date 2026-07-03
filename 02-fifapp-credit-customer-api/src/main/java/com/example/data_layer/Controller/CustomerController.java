package com.example.data_layer.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.data_layer.Model.Customer;

@RestController
public class CustomerController {
    @GetMapping("/api/customer/{id}")
    public Customer getCustomerbyId(@PathVariable Long id){
        return new Customer(
            id,
            "Budi Santoso",
            "67577868967858765877",
            "08654554387804"
        );
    }
}