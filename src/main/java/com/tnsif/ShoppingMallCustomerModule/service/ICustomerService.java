package com.tnsif.ShoppingMallCustomerModule.service;

import java.util.List;
import com.tnsif.ShoppingMallCustomerModule.entity.Customer;

public interface ICustomerService {
    Customer addCustomer(Customer customer);
    Customer updateCustomer(Customer customer);
    Customer searchCustomer(int id);
    List<Customer> getAllCustomers();
    boolean deleteCustomer(int id);
}