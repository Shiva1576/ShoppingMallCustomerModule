package com.tnsif.ShoppingMallCustomerModule.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.tnsif.ShoppingMallCustomerModule.entity.Customer;

@Repository
public interface ICustomerRepository extends JpaRepository<Customer, Integer> {
}