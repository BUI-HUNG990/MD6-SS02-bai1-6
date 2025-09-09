package edu.service.impl;

import edu.model.entity.Customer;
import edu.model.entity.CustomerStatus;
import edu.repository.CustomerRepository;
import edu.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class CustomerServiceImpl implements CustomerService {
    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Không tồn tại customer với id: " + id));
    }

    @Override
    public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public Customer updateCustomer(Customer customer) {
        customerRepository.findById(customer.getId())
                .orElseThrow(() -> new NoSuchElementException("Không tồn tại customer với id: " + customer.getId()));
        return customerRepository.save(customer);
    }

    @Override
    public void deleteCustomer(Long id) {
        customerRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Không tồn tại customer với id: " + id));
        customerRepository.deleteById(id);
    }

    @Override
    public Customer updateCustomerStatus(Long id, CustomerStatus status) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Không tồn tại customer với id: " + id));
        customer.setStatus(status);
        return customerRepository.save(customer);
    }

}

