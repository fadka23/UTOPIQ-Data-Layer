package com.example.data_layer.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javax.naming.NameNotFoundException;

import org.springframework.stereotype.Service;

import com.example.data_layer.DTO.Request.CustomerRequest;
import com.example.data_layer.DTO.Response.CustomerResponse;
import com.example.data_layer.Exception.NotFoundException;
import com.example.data_layer.Model.Customer;

@Service
public class CustomerService {
    private final List<Customer> customers = new ArrayList<>();

    public CustomerService(){
        customers.add(new Customer(1L, "Kayla aja", "87347838756872", "8945895689"));
        customers.add(new Customer(2L, "Edith aja", "94866894689984", "4265353252"));
        customers.add(new Customer(3L, "Bennet aja", "7685438689788", "4534654265"));
    }

    public List<CustomerResponse> getAllCustomers(){
        return this.customers.stream()
            .map(this::convertToResponseDTO)
            .collect(Collectors.toList());
    }

    public CustomerResponse getCustomerById(Long id){
        return this.customers.stream()
                .filter(customer -> customer.getId().equals(id))
                .findFirst()
                .map(this::convertToResponseDTO)
                .orElseThrow(() -> new NotFoundException("Customer dengan ID " + id + " tidak ditemukan"));
    }

    public CustomerResponse saveCustomer(CustomerRequest requestDTO){
        Long nextId = customers.isEmpty() ? 1L : customers.get(customers.size() - 1).getId() + 1;
        
        Customer newCustomer = new Customer();
        newCustomer.setId(nextId);
        newCustomer.setFullName(requestDTO.getFullName());
        newCustomer.setIdentityNumber(requestDTO.getIdentityNumber());
        newCustomer.setPhoneNumber(requestDTO.getPhoneNumber());

        customers.add(newCustomer);
        return convertToResponseDTO(newCustomer);
    }

    private CustomerResponse convertToResponseDTO(Customer customer){
        return new CustomerResponse(
            customer.getId(),
            customer.getFullName(),
            customer.getIdentityNumber(),
            customer.getPhoneNumber()
        );
    }
}