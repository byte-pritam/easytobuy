package com.demo.easytobuy.dto;

import com.demo.easytobuy.entity.Customer;

public record CustomerRequest(
     String firstName,
     String lastName,
     String email,
     String phoneNumber
)
{


}