package com.example.data_layer.rest;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.data_layer.DTO.Request.CustomerRequest;
import com.example.data_layer.DTO.Response.CustomerResponse;
import com.example.data_layer.Service.CustomerService;
import com.example.data_layer.common.NotFoundException;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/customers")
public class CustomerRestController {
    private final CustomerService customerService;

    public CustomerRestController(CustomerService customerService) {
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

    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponse> updateCustomer(@PathVariable Long id,
            @Valid @RequestBody CustomerRequest requestDTO) {
        CustomerResponse updateResponse = customerService.saveCustomer(requestDTO);
        return ResponseEntity.ok(updateResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomersById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<CustomerResponse> searchByEmailUsingJpql(
            @RequestParam(required = false, defaultValue = "") String email) {

        if (email.trim().isEmpty()) {
            throw new NotFoundException("Parameter email tidak boleh kosong");
        }

        CustomerResponse result = customerService.getCustomerByEmailUsingJpql(email);
        return ResponseEntity.ok(result);
    }
}