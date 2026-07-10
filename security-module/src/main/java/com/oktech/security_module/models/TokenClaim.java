package com.oktech.security_module.models;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TokenClaim {
    private Long userId;
    private String email;
    private String phoneNumber;
    private String role;
    private String fullName;
}
