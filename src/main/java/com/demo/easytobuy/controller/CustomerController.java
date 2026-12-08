package com.demo.easytobuy.controller;

import com.demo.easytobuy.dto.CustomerRequestDTO;
import com.demo.easytobuy.dto.CustomerResponseDTO;
import com.demo.easytobuy.dto.CustomerUpdateRequestDTO;
import com.demo.easytobuy.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private CustomerService customerService;

    @Autowired
    public CustomerController(CustomerService customerService){
        this.customerService=customerService;
    }

    @PostMapping("/save")
    public ResponseEntity<CustomerResponseDTO> saveCustomer(@RequestBody @Valid CustomerRequestDTO customer){
        System.out.println(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(customerService.saveCustomer(customer));
    }

    @PutMapping("/update/{customerId}")
    public CustomerResponseDTO updateCustomer(@PathVariable Long customerId, @RequestBody CustomerUpdateRequestDTO customer){
        return  customerService.updateCustomer(customerId,customer);
    }

    @PatchMapping("/partial-update/{customerId}")
    public CustomerResponseDTO partialUpdateCustomer(@PathVariable Long customerId,
                                                     @RequestBody CustomerUpdateRequestDTO customerUpdateRequest){
     return    customerService.updateCustomer(customerId,customerUpdateRequest);
    }

    @GetMapping("/{customerId}")
    public CustomerResponseDTO getCustomerById(@PathVariable Long customerId){
        return customerService.findByCustomerId(customerId);
    }

    @GetMapping()
    public List<CustomerResponseDTO> allCustomers(){
        return customerService.allCustomers();
    }

    @DeleteMapping("/delete/{customerId}")
    public CustomerResponseDTO deleteCustomer(@PathVariable Long customerId){
        return customerService.deleteCustomerById(customerId);
    }


}
