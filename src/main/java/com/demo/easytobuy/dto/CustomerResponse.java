package com.demo.easytobuy.dto;

import com.demo.easytobuy.entity.Customer;

import java.time.LocalDateTime;

public record CustomerResponse(
        Long customerId,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        LocalDateTime createdAt

) {
//    public CustomerResponse toCustomerResponseDTO(Customer customer){
//        CustomerResponse response = new CustomerResponse();
//
//    }
}
