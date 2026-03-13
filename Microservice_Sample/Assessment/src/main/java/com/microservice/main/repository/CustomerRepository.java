package com.microservice.main.repository;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.microservice.main.entity.Customer;

import jakarta.transaction.Transactional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long>{

    @Transactional
    default Customer updateOrInsert(Customer customer){
        return save(customer);
    }
    
    @Query("SELECT customer FROM Customer customer " + 
            "JOIN FETCH customer.savings savings WHERE customer.customerNumber = ?1")
    Customer findByCustomerNumber(Long customerNumber);
}
