package com.demo.easytobuy.service;

import com.demo.easytobuy.dto.CustomerRequest;
import com.demo.easytobuy.dto.CustomerResponse;
import com.demo.easytobuy.dto.CustomerUpdateRequest;
import com.demo.easytobuy.entity.Customer;
import org.springframework.stereotype.Service;

@Service
public interface CustomerService {

    public CustomerResponse saveCustomer(CustomerRequest customer);
    public CustomerResponse updateCustomer(Long customerId, CustomerUpdateRequest customer );
    public Customer deleteCustomerById(Long customerId);
    public Customer findByCustomerId(Long id);
}
