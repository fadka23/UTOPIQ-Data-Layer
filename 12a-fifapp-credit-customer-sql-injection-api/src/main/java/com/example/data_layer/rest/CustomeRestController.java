package com.example.data_layer.rest;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.data_layer.DTO.Request.CustomerRequest;
import com.example.data_layer.DTO.Response.CustomerResponse;
import com.example.data_layer.Service.CustomerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/customers")
public class CustomeRestController {
    private final CustomerService customerService;

    public CustomeRestController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("")
    public List<CustomerResponse> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> getCustomerById(@PathVariable Long id) {
        CustomerResponse response = customerService.getCustomerById(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping("")
    public ResponseEntity<CustomerResponse> createCustomer(@Valid @RequestBody CustomerRequest requestDTO) {
        CustomerResponse savedResponse = customerService.saveCustomer(requestDTO);
        return new ResponseEntity<>(savedResponse, HttpStatus.CREATED);
    }

    @GetMapping("/search/before")
    public ResponseEntity<List<CustomerResponse>> searchBefore(
            @RequestParam(required = false, defaultValue = "") String fullName) {
        List<CustomerResponse> results = customerService.searchCustomersBefore(fullName);
        return ResponseEntity.ok(results);
    }

    @GetMapping("/search/after")
    public ResponseEntity<List<CustomerResponse>> searchAfter(
            @RequestParam(required = false, defaultValue = "") String fullName) {
        List<CustomerResponse> results = customerService.searchCustomersAfter(fullName);
        return ResponseEntity.ok(results);
    }
}