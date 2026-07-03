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

    /**
     * Intentionally unsafe: used only to demonstrate SQL injection in a local lab.
     * Never construct SQL by concatenating data received from a request.
     */
    @Override
    @SuppressWarnings("unchecked")
    public List<Customer> findByFullNameBefore(String fullName) {
        String sql = "select * from customers where full_name = '" + fullName + "'";

        return entityManager.createNativeQuery(sql, Customer.class).getResultList();
    }

    /**
     * Safe version: the value is bound as data, so it cannot alter the SQL syntax.
     */
    @Override
    @SuppressWarnings("unchecked")
    public List<Customer> findByFullNameAfter(String fullName) {
        String sql = "select * from customers where full_name = :fullName";

        return entityManager.createNativeQuery(sql, Customer.class)
                .setParameter("fullName", fullName)
                .getResultList();
    }
}