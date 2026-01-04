package com.example.UserReg.DTO;

public class UserResponseDto {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;

    public UserResponseDto setId(Long id) {
        this.id = id;
        return this;
    }

    public UserResponseDto setFirstName(String firstName) {
        this.firstName = firstName;
        return this;
    }

    public UserResponseDto setLastName(String lastName) {
        this.lastName = lastName;
        return this;
    }

    public UserResponseDto setEmail(String email) {
        this.email = email;
        return this;
    }

    public UserResponseDto setPhone(String phone) {
        this.phone = phone;
        return this;
    }

    public Long getId() {
        return id;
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
}
