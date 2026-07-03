package com.example.data_layer.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.data_layer.Model.Customer;

@RestController
public class CustomerController {
    @GetMapping("/api/customer/{id}")
    public Customer getCustomerbyId(@PathVariable Long id) {
        return new Customer(
                id,
                "Budi Santoso",
                "67577868967858765877",
                "08654554387804");
    }

    @GetMapping("/api/customer")
    public List<Customer> getCustomers() {
        List<Customer> listCustomers = new ArrayList<>();
        listCustomers.add(new Customer(1L, "Kayla aja", "87347838756872", "8945895689"));
        listCustomers.add(new Customer(2L, "Edith aja", "94866894689984", "4265353252"));
        listCustomers.add(new Customer(3L, "Bennet aja", "7685438689788", "4534654265"));
        return listCustomers;
    }
}