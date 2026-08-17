package com.example.ecommerce.mapper;
import com.example.ecommerce.dto.user.request.UserCreationRequestDto;
import com.example.ecommerce.dto.user.response.UserCreationResponseDto;
import com.example.ecommerce.dto.user.response.UserLoginResponseDto;
import com.example.ecommerce.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
	public UserCreationResponseDto userToRes(User user){
		UserCreationResponseDto res = new UserCreationResponseDto();
		res.setId(user.getId());
		res.setName(user.getName());
		res.setEmail(user.getEmail());
		res.setRole(user.getRole());
		res.setCreatedAt(user.getCreatedAt());
		return res;
	}

	public User reqToUser(UserCreationRequestDto req){
		User user = new User();
		user.setName(req.getName());
		user.setRoleId(req.getRoleId());
		user.setEmail(req.getEmail());
		user.setPassword(req.getPassword());
		return user;
	}

	public UserLoginResponseDto loginResponseMapper(String accessToken, String refreshToken){
		UserLoginResponseDto res = new UserLoginResponseDto();
		res.setAccessToken(accessToken);
		res.setRefreshToken(refreshToken);
		return res;
	}
}
