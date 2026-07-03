package com.example.data_layer.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.data_layer.DTO.Request.CustomerRequest;
import com.example.data_layer.DTO.Response.CustomerResponse;
import com.example.data_layer.Entity.Customer;
import com.example.data_layer.common.NotFoundException;
import com.example.data_layer.dao.CustomerRepository;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<CustomerResponse> getAllCustomers() {
        return this.customerRepository.findAll().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    public CustomerResponse getCustomerById(Long id) {
        return this.customerRepository.findById(id).map(this::convertToResponseDTO)
                .orElseThrow(() -> new NotFoundException("Customer dengan ID " + id + " tidak ditemukan"));
    }

    public CustomerResponse saveCustomer(CustomerRequest requestDTO) {
        Customer newCustomer = new Customer();

        if (requestDTO.getId() != null) {
            newCustomer = this.customerRepository.findById(requestDTO.getId())
                    .orElseThrow(() -> new NotFoundException("Customer dengan ID " + requestDTO.getId() + " tidak ditemukan"));
        } else {
            newCustomer = new Customer();
        }

        newCustomer.setFullName(requestDTO.getFullName());

        newCustomer.setPhoneNumber(requestDTO.getPhoneNumber());

        newCustomer.setEmail(requestDTO.getEmail());

        Customer savedCustomer = this.customerRepository.save(newCustomer);
        return convertToResponseDTO(savedCustomer);
    }

    private CustomerResponse convertToResponseDTO(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getFullName(),
                customer.getPhoneNumber(),
                customer.getEmail(),
                customer.getCreatedAt()
        );
    }

    public void deleteCustomersById(Long id){
        Customer customer = this.customerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Customer dengan Id " + id + " tidak ditemukan"));
                this.customerRepository.delete(customer);
    }
}