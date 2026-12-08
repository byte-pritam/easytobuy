package com.demo.easytobuy.service;

import com.demo.easytobuy.dto.CustomerRequestDTO;
import com.demo.easytobuy.dto.CustomerResponseDTO;
import com.demo.easytobuy.dto.CustomerUpdateRequestDTO;
import com.demo.easytobuy.entity.Customer;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CustomerService {

    public CustomerResponseDTO saveCustomer(CustomerRequestDTO customer);
    public CustomerResponseDTO updateCustomer(Long customerId, CustomerUpdateRequestDTO customer );
    public CustomerResponseDTO deleteCustomerById(Long customerId);
    public CustomerResponseDTO findByCustomerId(Long id);
    public List<CustomerResponseDTO> allCustomers();
}
