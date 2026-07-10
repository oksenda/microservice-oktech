package com.oktech.gateway_service.models;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TokenClaimGateway {
    private Long userId;
    private String email;
    private String phoneNumber;
    private String role;
    private String fullName;
}
