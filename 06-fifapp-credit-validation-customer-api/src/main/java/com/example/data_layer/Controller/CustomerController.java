package com.example.data_layer.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.data_layer.DTO.Request.CustomerRequest;
import com.example.data_layer.DTO.Response.CustomerResponse;
import com.example.data_layer.Model.Customer;
import com.example.data_layer.Service.CustomerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/customers")
public class CustomerController{
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService){
        this.customerService = customerService;
    }

    @GetMapping("")
    public List<CustomerResponse> getAllCustomers(){
        return customerService.getAllCustomers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> getCustomerById(@PathVariable Long id){
        CustomerResponse response = customerService.getCustomerById(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping("")
    public ResponseEntity<CustomerResponse> createCustomer(@Valid @RequestBody CustomerRequest requestDTO){
        CustomerResponse savedResponse = customerService.saveCustomer(requestDTO);
        return new ResponseEntity<>(savedResponse, HttpStatus.CREATED);
    }
}