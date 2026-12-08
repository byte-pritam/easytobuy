package com.demo.easytobuy.dto;

import java.time.LocalDateTime;

public record CustomerResponseDTO(
        Long customerId,
        String firstName,
        String lastName,
        String email,
        String phoneNumber

) {
//    public CustomerResponse toCustomerResponseDTO(Customer customer){
//        CustomerResponse response = new CustomerResponse();
//
//    }
}
