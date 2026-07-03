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
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerDAO;

    public CustomerServiceImpl(CustomerRepository customerDAO) {
        this.customerDAO = customerDAO;
    }

    public List<CustomerResponse> getAllCustomers() {
        return this.customerDAO.findAll().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CustomerResponse getCustomerById(Long id) {
        return this.customerDAO.findById(id)
                .map(this::convertToResponseDTO)
                .orElseThrow(() -> new NotFoundException("Customer dengan ID " + id + " tidak ditemukan"));
    }

    @Override
    public CustomerResponse saveCustomer(CustomerRequest requestDTO) {
        Customer newCustomer = new Customer();
        newCustomer.setFullName(requestDTO.getFullName());
        newCustomer.setPhoneNumber(requestDTO.getPhoneNumber());
        newCustomer.setEmail(requestDTO.getEmail());

        Customer savedCustomer = this.customerDAO.save(newCustomer);

        return convertToResponseDTO(savedCustomer);
    }

    private CustomerResponse convertToResponseDTO(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getFullName(),
                customer.getPhoneNumber(),
                customer.getEmail(),
                customer.getCreatedAt());
    }

    @Override
    public void deleteCustomersById(Long id) {
        Customer customer = this.customerDAO.findById(id)
                .orElseThrow(() -> new NotFoundException("Customer dengan Id " + id + " tidak ditemukan"));
        this.customerDAO.delete(customer);
    }

    @Override
    public CustomerResponse getCustomerByEmailUsingJpql(String email) {
        return this.customerDAO.findByEmailUsingJpql(email)
                .map(this::convertToResponseDTO)
                .orElseThrow(() -> new NotFoundException("Customer dengan email " + email + " tidak ditemukan"));
    }
}