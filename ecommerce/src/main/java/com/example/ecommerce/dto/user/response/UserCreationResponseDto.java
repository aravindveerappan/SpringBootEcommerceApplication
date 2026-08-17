package com.example.ecommerce.dto.user.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserCreationResponseDto {
	
	private Long id;
	private String name;
	private String email;
	private String role;
	private LocalDateTime createdAt;
	
}
