package com.oktech.user_service.services.user;

import com.oktech.user_service.dtos.user.RegisterUserDto;
import com.oktech.user_service.dtos.user.UserDto;

public interface UserService {
    RegisterUserDto register(RegisterUserDto registerUserDto);

    UserDto getMyDetails(Long userId);
}
