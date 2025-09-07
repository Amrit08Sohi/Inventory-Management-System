package com.amrit.Inventory.Management.System.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class SignUpRequestDTO {

    private String username;

    @Email(message = "Invalid email format")
    private String email;
    @NotBlank(message = "password is required")
    private String password;

}
