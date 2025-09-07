package com.amrit.Inventory.Management.System.DTO;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;


@Data
public class LoginRequestDTO {

//    @NotBlank(message = "Username is required")
//    private String username;


    @NotBlank(message = "Password is required")
    private String password;

    @NotBlank(message = "email is required")
    @Email(message = "Invalid Email format")
    private String email;
}
