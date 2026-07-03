package com.example.data_layer.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.data_layer.Model.Customer;

@Repository
public class CustomerRepository {
    private final List<Customer> customers = new ArrayList<>();

    public CustomerRepository() {
        customers.add(new Customer(1L, "Kayla aja", "87347838756872", "8945895689"));
        customers.add(new Customer(2L, "Edith aja", "94866894689984", "4265353252"));
        customers.add(new Customer(3L, "Bennet aja", "7685438689788", "4534654265"));
    }

    public List<Customer> findAll() {
        return new ArrayList<>(this.customers);
    }

    public Optional<Customer> findById(Long id) {
        return this.customers.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }

    public Customer save(Customer customer) {
        if (customer.getId() == null) {
            Long nextId = customers.isEmpty() ? 1L : customers.get(customers.size() - 1).getId() + 1;
            customer.setId(nextId);
        }
        customers.add(customer);
        return customer;
    }
}