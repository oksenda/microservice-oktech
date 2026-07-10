package com.oktech.user_service.dtos.user;

import com.oktech.user_service.models.user.UserModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UserDto {
    private Long userId;
    private String email;
    private String fullName;
    private String phoneNumber;
    private String role;
    public UserDto(UserModel user) {
        userId = user.getId();
        email = user.getEmail();
        fullName = user.getFullName();
        phoneNumber = user.getPhoneNumber();
        this.role = user.getRole();
    }
}
