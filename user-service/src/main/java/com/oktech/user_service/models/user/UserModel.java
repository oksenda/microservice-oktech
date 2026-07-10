package com.oktech.user_service.models.user;

import com.oktech.user_service.dtos.user.RegisterUserDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UserModel {
    private Long id;
    private String email;
    private String password;
    private String fullName;
    private String phoneNumber;
    private String role;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public UserModel(RegisterUserDto registerUserDto,String role,String passwordEncoder) {
        email = registerUserDto.getEmail();
        password = passwordEncoder;
        fullName = registerUserDto.getFullName();
        phoneNumber = registerUserDto.getPhoneNumber();
        this.role = role;
        isActive = true;
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
}
