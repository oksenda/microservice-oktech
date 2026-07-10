package com.oktech.user_service.validations.user.register;

import com.oktech.user_service.dtos.user.RegisterUserDto;
import com.oktech.user_service.mappers.user.UserMapper;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class RegisterValidator implements ConstraintValidator<RegisterValidation, RegisterUserDto> {
    private final UserMapper userMapper;

    public RegisterValidator(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public boolean isValid(RegisterUserDto value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }
        if (value.getEmail() == null || value.getEmail().isBlank()
                || value.getPassword() == null || value.getPassword().isBlank()
                || value.getConfirmPassword() == null || value.getConfirmPassword().isBlank()) {
            return true;
        }

        context.disableDefaultConstraintViolation();

        if (!value.getPassword().equals(value.getConfirmPassword())) {
            context.buildConstraintViolationWithTemplate("Password dan konfirmasi password tidak sama.")
                    .addPropertyNode("confirmPassword")
                    .addConstraintViolation();
            return false;
        }

        if (userMapper.isExistEmail(value.getUserId(), value.getEmail())) {
            context.buildConstraintViolationWithTemplate("Email sudah terdaftar.")
                    .addPropertyNode("email")
                    .addConstraintViolation();
            return false;
        }

        return true;
    }
}
