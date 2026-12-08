package com.demo.easytobuy.service.impl;

import com.demo.easytobuy.dto.CustomerRequestDTO;
import com.demo.easytobuy.dto.CustomerResponseDTO;
import com.demo.easytobuy.dto.CustomerUpdateRequestDTO;
import com.demo.easytobuy.entity.Customer;
import com.demo.easytobuy.exception.CustomerNotFound;
import com.demo.easytobuy.repository.CustomerRepository;
import com.demo.easytobuy.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerServiceImpl implements CustomerService {

    private CustomerRepository customerRepository;

    @Autowired
    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public CustomerResponseDTO saveCustomer(CustomerRequestDTO customerRequest) {

        Customer customer = new Customer();
        customer.setFirstName(customerRequest.firstName());
        customer.setLastName(customerRequest.lastName());
        customer.setEmail(customerRequest.email());
        customer.setPhoneNumber(customerRequest.phoneNumber());

        Customer savedCustomer = customerRepository.save(customer);
        CustomerResponseDTO response = new CustomerResponseDTO(
                savedCustomer.getCustomerId(),
                savedCustomer.getFirstName(),
                savedCustomer.getLastName(),
                savedCustomer.getEmail(),
                savedCustomer.getPhoneNumber()
        );

        return response;
    }


    @Transactional
    @Override
    public CustomerResponseDTO updateCustomer(Long customerId, CustomerUpdateRequestDTO customer) {
        Customer existingCustomer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer doesn't exist with id :" + customerId));
        System.out.println(existingCustomer);
        System.out.println(customer);
        if (customer.getFirstName() != null) {
            existingCustomer.setFirstName(customer.getFirstName());
        }
        if (customer.getLastName() != null) {
            existingCustomer.setLastName(customer.getLastName());
        }
        if (customer.getEmail() != null) {
            existingCustomer.setEmail(customer.getEmail());
        }
        if (customer.getPhoneNumber() != null) {
            existingCustomer.setPhoneNumber(String.valueOf(customer.getPhoneNumber()));
        }
        System.out.println(">>>>> exist");
        System.out.println(existingCustomer);
        CustomerResponseDTO response = new CustomerResponseDTO(
                existingCustomer.getCustomerId(),
                existingCustomer.getFirstName(),
                existingCustomer.getLastName(),
                existingCustomer.getEmail(),
                existingCustomer.getPhoneNumber()
        );
        return response;
    }

    @Override
    public CustomerResponseDTO findByCustomerId(Long id) {

        Customer existingCustomer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFound("Customer doesn't exist with id :" + id));
        CustomerResponseDTO response = new CustomerResponseDTO(
                existingCustomer.getCustomerId(),
                existingCustomer.getFirstName(),
                existingCustomer.getLastName(),
                existingCustomer.getEmail(),
                existingCustomer.getPhoneNumber()
        );
        return response;
    }

    public List<CustomerResponseDTO> allCustomers() {
        List<Customer> list = customerRepository.findAll();
        // used here stream API to convert Customer object to CustomerDTO object
        List<CustomerResponseDTO> responseDTOList = list.stream()
                .map(customer -> new CustomerResponseDTO(
                        customer.getCustomerId(),
                        customer.getFirstName(),
                        customer.getLastName(),
                        customer.getEmail(),
                        customer.getPhoneNumber()
                ))
                .collect(Collectors.toList());
        return responseDTOList;
    }

    @Override
    @Transactional
    public CustomerResponseDTO deleteCustomerById(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow( () -> new RuntimeException("Cusomer is not found with ID :"+ customerId));
        if(customer != null){
           customerRepository.deleteById(customerId);
        }
        CustomerResponseDTO responseDTO = new CustomerResponseDTO(
                customer.getCustomerId(),
                customer.getFirstName(),
                customer.getLastName(),
                customer.getEmail(),
                customer.getPhoneNumber()
        );

        return responseDTO;
    }
}
