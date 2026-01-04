package com.example.UserReg.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserRegisterRequestDto {

    @NotBlank(message = "First name is required")
    private String firstName;
    private String lastName;

    @Email(message = "Email must be valid")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Phone number is required")
    @Size(min = 10, max = 10, message = "Phone must be 10 digits")
    private String phone;

    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters")
    private String password;

    public UserRegisterRequestDto setFirstName(String firstName) {
        this.firstName = firstName;
        return this;
    }

    public UserRegisterRequestDto setLastName(String lastName) {
        this.lastName = lastName;
        return this;
    }

    public UserRegisterRequestDto setEmail(String email) {
        this.email = email;
        return this;
    }

    public UserRegisterRequestDto setPhone(String phone) {
        this.phone = phone;
        return this;
    }

    public UserRegisterRequestDto setPassword(String password) {
        this.password = password;
        return this;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getPassword() {
        return password;
    }
}
