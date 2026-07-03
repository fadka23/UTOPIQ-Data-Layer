package com.example.data_layer.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.data_layer.DTO.Request.CustomerRequest;
import com.example.data_layer.DTO.Response.CustomerResponse;

@Service
public interface CustomerService {
    List<CustomerResponse> getAllCustomers();

    CustomerResponse getCustomerById(Long id);

    CustomerResponse saveCustomer(CustomerRequest requestDTO);

    void deleteCustomersById(Long id);

    CustomerResponse getCustomerByEmailUsingJpql(String email);
}