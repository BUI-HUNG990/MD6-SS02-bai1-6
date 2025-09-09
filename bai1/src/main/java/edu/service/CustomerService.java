package edu.service;

import edu.model.entity.Customer;
import edu.model.entity.CustomerStatus;

import java.util.List;

public interface CustomerService {
    List<Customer> getAllCustomers();
    Customer getCustomerById(Long id);
    Customer createCustomer(Customer customer);
    Customer updateCustomer(Customer customer);
    void deleteCustomer(Long id);
    Customer updateCustomerStatus(Long id, CustomerStatus status);
}

