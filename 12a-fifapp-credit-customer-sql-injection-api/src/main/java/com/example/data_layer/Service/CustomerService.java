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
    List<CustomerResponse> searchCustomersBefore(String fullName);
    List<CustomerResponse> searchCustomersAfter(String fullName);
}


// public class CustomerService {
//     private final CustomerDAO customerRepository;

//     public CustomerService(CustomerDAO customerRepository) {
//         this.customerRepository = customerRepository;
//     }

//     public List<CustomerResponse> getAllCustomers() {
//         return this.customerRepository.findAll().stream()
//                 .map(this::convertToResponseDTO)
//                 .collect(Collectors.toList());
//     }

//     public CustomerResponse getCustomerById(Long id) {
//         return this.customerRepository.findById(id).map(this::convertToResponseDTO)
//                 .orElseThrow(() -> new NotFoundException("Customer dengan ID " + id + " tidak ditemukan"));
//     }

//     public CustomerResponse saveCustomer(CustomerRequest requestDTO) {
//         Customer newCustomer = new Customer();

//         newCustomer.setFullName(requestDTO.getFullName());

//         newCustomer.setPhoneNumber(requestDTO.getPhoneNumber());

//         newCustomer.setEmail(requestDTO.getEmail());

//         Customer savedCustomer = this.customerRepository.save(newCustomer);
//         return convertToResponseDTO(savedCustomer);
//     }

//     private CustomerResponse convertToResponseDTO(Customer customer) {
//         return new CustomerResponse(
//                 customer.getId(),
//                 customer.getFullName(),
//                 customer.getPhoneNumber(),
//                 customer.getEmail(),
//                 customer.getCreatedAt()
//         );
//     }
// }