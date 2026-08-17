package com.example.ecommerce.serviceImp;

import com.example.ecommerce.dto.user.request.UserCreationRequestDto;
import com.example.ecommerce.dto.user.request.UserLoginRequestDto;
import com.example.ecommerce.dto.user.response.UserCreationResponseDto;
import com.example.ecommerce.dto.user.response.UserLoginResponseDto;
import com.example.ecommerce.entity.User;
import com.example.ecommerce.entity.UserPrincipal;
import com.example.ecommerce.exception.CommenException;
import com.example.ecommerce.mapper.UserMapper;
import com.example.ecommerce.repository.UserRepository;
import com.example.ecommerce.security.JWTService;
import com.example.ecommerce.service.UserService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImp implements UserService {

	private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
	private JWTService jwtService;
	private AuthenticationManager authenticationManager;


	private final UserRepository userRepository;
	private final UserMapper userMapper;

	public UserServiceImp(UserRepository userRepository,UserMapper userMapper,JWTService jwtService,AuthenticationManager authenticationManager ) {
		this.userRepository = userRepository;
		this.userMapper = userMapper;
		this.jwtService = jwtService;
		this.authenticationManager = authenticationManager;
	}

	@Override
	public UserCreationResponseDto createUser(UserCreationRequestDto req) {
		if(userRepository.existsByEmail(req.getEmail())){
			throw new CommenException("Email Already Exists");
		}
		req.setPassword(encoder.encode(req.getPassword()));
		User newUser = userMapper.reqToUser(req);
		User getUserDetailsUser = userRepository.save(newUser);
		return userMapper.userToRes(getUserDetailsUser);
	}

	@Override
	public List<UserCreationResponseDto> getAllUsers(){
		List<UserCreationResponseDto> users = new ArrayList<>();
		userRepository.findAll().forEach(user -> users.add(userMapper.userToRes(user)));
		return users;
	}

	@Override
	public UserLoginResponseDto verifyUser(UserLoginRequestDto req){
		Authentication authentication = authenticationManager.authenticate( new UsernamePasswordAuthenticationToken(req.email,req.password) );
		if(authentication.isAuthenticated()){
			String accessToken = jwtService.generateAccessToken(req.email);
			String refreshToken = jwtService.generateRefreshToken(req.email);
			return userMapper.loginResponseMapper(accessToken,refreshToken);
    	}
		throw new CommenException("User Not Authenticated");
	}
	
}
