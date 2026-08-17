package com.example.ecommerce.controller;

import com.example.ecommerce.dto.user.request.UserCreationRequestDto;
import com.example.ecommerce.dto.user.request.UserLoginRequestDto;
import com.example.ecommerce.dto.user.response.UserCreationResponseDto;
import com.example.ecommerce.dto.user.response.UserLoginResponseDto;
import com.example.ecommerce.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SignInUp {

    private final UserService userService;
    public SignInUp(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    private UserCreationResponseDto register(@RequestBody UserCreationRequestDto req){
        return userService.createUser(req);
    }

    @PostMapping("/login")
    private UserLoginResponseDto login(@RequestBody UserLoginRequestDto req){
        return userService.verifyUser(req);
    }
}
