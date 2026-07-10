package com.oktech.auth_service.controllers;

import com.oktech.auth_service.dtos.AuthResponseDto;
import com.oktech.auth_service.dtos.LoginDto;
import com.oktech.auth_service.services.authService.AuthService;
import com.oktech.base_module.dtos.global.ApiResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/auth")
@RequiredArgsConstructor
public class AuthRestController {

    private final AuthService authService;

    @PostMapping("login")
    public ResponseEntity<ApiResponseDto<AuthResponseDto>> login(@RequestBody LoginDto loginDto) {
        AuthResponseDto response = authService.login(loginDto);
        return ResponseEntity.ok(ApiResponseDto.success("Login berhasil", response));
    }
}
