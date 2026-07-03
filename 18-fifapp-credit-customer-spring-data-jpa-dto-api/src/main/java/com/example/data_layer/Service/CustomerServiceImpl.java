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

    private final CustomerRepository customerRepository;

    // Inject Repository ke dalam Service
    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<CustomerResponse> getAllCustomers() {
        return this.customerRepository.findAll().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    public CustomerResponse getCustomerById(Long id) {
        return this.customerRepository.findById(id)
                .map(this::convertToResponseDTO)
                .orElseThrow(() -> new NotFoundException("Customer dengan ID " + id + " tidak ditemukan"));
    }

    public CustomerResponse saveCustomer(CustomerRequest requestDTO) {
        Customer customer;

        if (requestDTO.getId() != null) {
            customer = this.customerRepository.findById(requestDTO.getId())
                    .orElseThrow(() -> new NotFoundException(
                            "Customer dengan ID " + requestDTO.getId() + " tidak ditemukan"));
        } else {
            customer = new Customer();
        }

        customer.setFullName(requestDTO.getFullName());
        customer.setPhoneNumber(requestDTO.getPhoneNumber());
        customer.setEmail(requestDTO.getEmail());

        Customer savedCustomer = this.customerRepository.save(customer);
        return convertToResponseDTO(savedCustomer);
    }

    public void deleteCustomersById(Long id) {
        if (!this.customerRepository.existsById(id)) {
            throw new NotFoundException("Customer dengan ID " + id + " tidak ditemukan");
        }
        this.customerRepository.deleteById(id);
    }

    public CustomerResponse getCustomerByEmailUsingJpql(String email) {
        return this.customerRepository.findByEmailUsingJpql(email)
                .map(this::convertToResponseDTO)
                .orElseThrow(() -> new NotFoundException("Customer dengan email " + email + " tidak ditemukan"));
    }

    private CustomerResponse convertToResponseDTO(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getFullName(),
                customer.getPhoneNumber(),
                customer.getEmail(),
                customer.getCreatedAt());
    }
}