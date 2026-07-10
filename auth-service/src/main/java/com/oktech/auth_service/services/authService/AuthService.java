package com.oktech.auth_service.services.authService;

import com.oktech.auth_service.dtos.AuthResponseDto;
import com.oktech.auth_service.dtos.LoginDto;

public interface AuthService {

    AuthResponseDto login(LoginDto loginDto);
}
