package com.example.UserReg.Controller;

import com.example.UserReg.DTO.UserRegisterRequestDto;
import com.example.UserReg.DTO.UserResponseDto;
import com.example.UserReg.Service.UserService;
import com.example.UserReg.model.User;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> register(@Valid @RequestBody UserRegisterRequestDto request) {
        UserResponseDto response = userService.registerUser(request);
        return ResponseEntity.ok(response);
    }
}
