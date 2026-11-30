package com.demo.easytobuy.controller;

import com.demo.easytobuy.dto.CustomerRequest;
import com.demo.easytobuy.dto.CustomerResponse;
import com.demo.easytobuy.dto.CustomerUpdateRequest;
import com.demo.easytobuy.entity.Customer;
import com.demo.easytobuy.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    private CustomerService customerService;

    @Autowired
    public CustomerController(CustomerService customerService){
        this.customerService=customerService;
    }

    @PostMapping("/save")
    public CustomerResponse saveCustomer(@RequestBody CustomerRequest customer){
        System.out.println(customer);
        return customerService.saveCustomer(customer);
    }

    @PutMapping("/update/{customerId}")
    public CustomerResponse updateCustomer(@PathVariable Long customerId, @RequestBody CustomerUpdateRequest customer){
        return  customerService.updateCustomer(customerId,customer);
    }

    @PatchMapping("/partial-update/{customerId}")
    public CustomerResponse partialUpdateCustomer(@PathVariable Long customerId,
                                          @RequestBody CustomerUpdateRequest customerUpdateRequest){
     return    customerService.updateCustomer(customerId,customerUpdateRequest);
    }

    @GetMapping("/{customerId}")
    public CustomerResponse getCustomerById(@PathVariable Long customerId){

    }



}
