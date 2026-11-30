package com.demo.easytobuy.dto;

import lombok.Data;

@Data
public class CustomerUpdateRequest {

    private String firstName;

    private String lastName;
    private String email;
    private Long phoneNumber;


}
