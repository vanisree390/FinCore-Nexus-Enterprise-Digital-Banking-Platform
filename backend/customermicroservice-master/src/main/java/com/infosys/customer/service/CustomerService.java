package com.infosys.customer.service;
import com.infosys.customer.entity.Customer;
import java.util.List;
import java.util.UUID;

public interface CustomerService {
    Customer createCustomer(Customer customer);
    Customer getCustomerById(UUID customerId);
    List<Customer> getAllCustomers();

    List<Customer> getAllCustomer();

    Customer updateCustomer(UUID customerId, Customer customer);
    void deleteCustomer(UUID customerId);
}
