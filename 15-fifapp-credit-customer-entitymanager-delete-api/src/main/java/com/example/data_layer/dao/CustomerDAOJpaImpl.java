package com.example.data_layer.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.data_layer.Entity.Customer;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

@Repository
public class CustomerDAOJpaImpl implements CustomerDAO {

    private final EntityManager entityManager;

    public CustomerDAOJpaImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Customer> findAll() {
        TypedQuery<Customer> query =
                entityManager.createQuery("SELECT c FROM Customer c", Customer.class);

        return query.getResultList();
    }

    @Override
    public Optional<Customer> findById(Long id) {
        return Optional.ofNullable(entityManager.find(Customer.class, id));
    }

    @Override
    @Transactional
    public Customer save(Customer cust) {
        if (cust.getId() == null) {
            entityManager.persist(cust);
            return cust;
        }

        return entityManager.merge(cust);
    }

    @Override
    @Transactional
    public void delete(Customer customer){
        entityManager.remove(customer);
    }
}