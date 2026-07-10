package com.oktech.auth_service.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AuthUserModel {
    private Long id;
    private String email;
    private String password;
    private String fullName;
    private String phoneNumber;
    private String role;
    private Boolean isActive;
}
