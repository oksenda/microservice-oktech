package com.oktech.auth_service.services.authService;

import com.oktech.auth_service.dtos.AuthResponseDto;
import com.oktech.auth_service.dtos.LoginDto;
import com.oktech.auth_service.mappers.AuthMapper;
import com.oktech.auth_service.models.AuthUserModel;
import com.oktech.security_module.models.TokenClaim;
import com.oktech.security_module.utilities.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthMapper authMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Override
    public AuthResponseDto login(LoginDto loginDto) {
        AuthUserModel user = authMapper.findByEmail(loginDto.getEmail());

        if (user == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Email atau password salah");
        }

        if (!passwordEncoder.matches(loginDto.getPassword(), user.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Email atau password salah");
        }

        TokenClaim tokenClaim = TokenClaim.builder()
                .userId(user.getId())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .phoneNumber(user.getPhoneNumber())
                .role(user.getRole())
                .build();

        String token = jwtUtil.generateToken(user.getEmail(), tokenClaim);

        return new AuthResponseDto(token, user.getEmail(), user.getFullName());
    }
}
