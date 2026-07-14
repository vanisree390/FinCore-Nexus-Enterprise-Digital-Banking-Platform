
package com.infosys.customer.controller;

import com.infosys.customer.entity.Customer;
import com.infosys.customer.feign.CustomerFeignClient;
import com.infosys.customer.service.CustomerService;
import org.hibernate.annotations.TargetEmbeddable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping
    public Customer createCustomer(@RequestBody Customer customer) {
        return customerService.createCustomer(customer);
    }

    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable UUID id) {
        return customerService.getCustomerById(id);
    }

    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @PutMapping("/{id}")
    public Customer updateCustomer(@PathVariable UUID id, @RequestBody Customer customer) {
        return customerService.updateCustomer(id, customer);
    }

    @DeleteMapping("/{id}")
    public String deleteCustomer(@PathVariable UUID id) {
        customerService.deleteCustomer(id);
        return "Customer deleted successfully";
    }

    //---for feign client
    @Autowired
    private CustomerFeignClient customerFeignClient;

    @GetMapping("/hello")
    public String hello(){
        return "Hello from Customer Service";
    }

    @GetMapping("/check-feign")
    public String checkFeign(){
        return customerFeignClient.hello();
    }
}