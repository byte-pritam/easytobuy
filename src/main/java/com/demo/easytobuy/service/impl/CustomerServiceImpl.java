package com.demo.easytobuy.service.impl;

import com.demo.easytobuy.dto.CustomerRequest;
import com.demo.easytobuy.dto.CustomerResponse;
import com.demo.easytobuy.dto.CustomerUpdateRequest;
import com.demo.easytobuy.entity.Customer;
import com.demo.easytobuy.repository.CustomerRepository;
import com.demo.easytobuy.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
public class CustomerServiceImpl implements CustomerService {

    private CustomerRepository customerRepository;

    @Autowired
    public CustomerServiceImpl(CustomerRepository customerRepository){
        this.customerRepository= customerRepository;
    }
    @Override
    public CustomerResponse saveCustomer(CustomerRequest customerRequest) {

        Customer customer = new Customer();
        customer.setFirstName(customerRequest.firstName());
        customer.setLastName(customerRequest.lastName());
        customer.setEmail(customerRequest.email());
        customer.setPhoneNumber(customerRequest.phoneNumber());

        Customer savedCustomer = customerRepository.save(customer);
        CustomerResponse response = new CustomerResponse(
                savedCustomer.getCustomerId(),
                savedCustomer.getFirstName(),
                savedCustomer.getLastName(),
                savedCustomer.getEmail(),
                savedCustomer.getPhoneNumber(),
                savedCustomer.getUpdatedAt()
        );

        return response;
    }


    @Transactional
    @Override
    public CustomerResponse updateCustomer(Long customerId, CustomerUpdateRequest customer){
        Customer existingCustomer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer doesn't exist with id :"+customerId));
        System.out.println(existingCustomer);
        System.out.println(customer);
        if(customer.getFirstName() != null){
            existingCustomer.setFirstName(customer.getFirstName());
        }
        if(customer.getLastName() != null){
            existingCustomer.setLastName(customer.getLastName());
        }
        if(customer.getEmail() != null){
            existingCustomer.setEmail(customer.getEmail());
        }
        if(customer.getPhoneNumber() != null){
            existingCustomer.setPhoneNumber(String.valueOf(customer.getPhoneNumber()));
        }
        System.out.println(">>>>> exist");
        System.out.println(existingCustomer);
        CustomerResponse response = new CustomerResponse(
                existingCustomer.getCustomerId(),
                existingCustomer.getFirstName(),
                existingCustomer.getLastName(),
                existingCustomer.getEmail(),
                existingCustomer.getPhoneNumber(),
                existingCustomer.getUpdatedAt()
        );
        return response;
    }

    @Override
    public Customer deleteCustomerById(Long customerId) {
        return null;
    }

    @Override
    public Customer findByCustomerId(Long id) {

        Customer existingCustomer = customerRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Customer doesn't exist with id :"+id) );
        
        return null;
    }
}
