package com.oktech.user_service.controllers;

import com.oktech.base_module.dtos.global.ApiResponseDto;
import com.oktech.base_module.groups.InsertGroup;
import com.oktech.security_module.utilities.JwtUtil;
import com.oktech.user_service.dtos.user.RegisterUserDto;
import com.oktech.user_service.dtos.user.UserDto;
import com.oktech.user_service.services.user.UserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/user")
@RequiredArgsConstructor
public class UserRestControllers {
    private final UserService userService;
    private final JwtUtil jwtUtil;

    @GetMapping("test")
    public ResponseEntity<ApiResponseDto<String>> test(){
        return ResponseEntity.ok(ApiResponseDto.success("test"));
    }

    @PostMapping("register")
    public ResponseEntity<ApiResponseDto<RegisterUserDto>> register(@Validated(InsertGroup.class) @RequestBody RegisterUserDto registerUserDto){
        return ResponseEntity.ok(ApiResponseDto.success(userService.register(registerUserDto)));
    }

    @GetMapping("me")
    public ResponseEntity<ApiResponseDto<UserDto>> getMyDetails(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        String token = authHeader.substring(7);
        Long userId = jwtUtil.extractUserId(token);
        return ResponseEntity.ok(ApiResponseDto.success(userService.getMyDetails(userId)));
    }
}
