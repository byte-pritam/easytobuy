package com.demo.easytobuy.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CustomerRequestDTO(
        @NotBlank(message = "Provide first Name")
        @Size(max = 20, message = "First name can not exceed 20 character")
        String firstName,

        @NotBlank
        @Size(max = 20, message = "Last name can not exceed 20 character")
        String lastName,

        @NotNull(message = "Please provide email")
        @Email(message = "Please provide valid email")
        String email,

        @NotBlank(message = "Phone number is required")
        String phoneNumber
)
{


}