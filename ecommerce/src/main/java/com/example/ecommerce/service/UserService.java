package com.example.ecommerce.service;

import com.example.ecommerce.dto.user.request.UserCreationRequestDto;
import com.example.ecommerce.dto.user.request.UserLoginRequestDto;
import com.example.ecommerce.dto.user.response.UserCreationResponseDto;
import com.example.ecommerce.dto.user.response.UserLoginResponseDto;

import java.util.List;
import java.util.Optional;

public interface UserService {

	UserCreationResponseDto createUser(UserCreationRequestDto req);

	List<UserCreationResponseDto> getAllUsers();

	UserLoginResponseDto verifyUser(UserLoginRequestDto req);
}
