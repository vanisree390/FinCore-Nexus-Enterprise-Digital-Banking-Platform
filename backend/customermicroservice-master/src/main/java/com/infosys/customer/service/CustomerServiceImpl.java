package com.infosys.customer.service;
import com.infosys.customer.entity.Customer;
import com.infosys.customer.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CustomerServiceImpl implements CustomerService{

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public Customer createCustomer(Customer customer){
        return customerRepository.save(customer);
    }

    @Override
    public Customer getCustomerById(UUID customerId){
        return customerRepository.findById(customerId)
                .orElseThrow(()->new RuntimeException("Customer not found"));
    }

     @Override
     public List<Customer> getAllCustomers(){
        return customerRepository.findAll();
     }

    @Override
    public List<Customer> getAllCustomer() {
        return List.of();
    }

    @Override
    public Customer updateCustomer(UUID customerId, Customer customer){
        Customer existing= getCustomerById(customerId);
        existing.setName(customer.getName());
        existing.setKycStatus(customer.getKycStatus());
        return customerRepository.save(existing);
     }

     @Override
    public void deleteCustomer(UUID customerId){
        customerRepository.deleteById(customerId);
     }
}
