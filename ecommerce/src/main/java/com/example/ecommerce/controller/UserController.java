package com.example.ecommerce.controller;
import com.example.ecommerce.dto.user.request.UserCreationRequestDto;
import com.example.ecommerce.dto.user.response.UserCreationResponseDto;
import com.example.ecommerce.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/getAllUsers")
    private List<UserCreationResponseDto> getAllUsers(){
        return userService.getAllUsers();
    }

}
