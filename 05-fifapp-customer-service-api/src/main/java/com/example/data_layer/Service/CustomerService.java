package com.example.data_layer.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.data_layer.Model.Customer;

@Service
public class CustomerService {
    private final List<Customer> customers = new ArrayList<>();

    public CustomerService(){
        customers.add(new Customer(1L, "Kayla aja", "87347838756872", "8945895689"));
        customers.add(new Customer(2L, "Edith aja", "94866894689984", "4265353252"));
        customers.add(new Customer(3L, "Bennet aja", "7685438689788", "4534654265"));
    }

    public List<Customer> getAllCustomers(){
        return this.customers;
    }

    public Customer getCustomerById(Long id){
        return this.customers.stream()
                .filter(customer -> customer.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Customer savCustomer(Customer newCustomer){
        Long nextId = customers.isEmpty() ? 1L : customers.get(customers.size() - 1).getId() + 1;
        newCustomer.setId(nextId);

        customers.add(newCustomer);
        return newCustomer;
    }
}