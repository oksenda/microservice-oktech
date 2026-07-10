package com.oktech.user_service.dtos.user;

import com.oktech.base_module.groups.InsertGroup;
import com.oktech.user_service.models.user.UserModel;
import com.oktech.user_service.validations.user.register.RegisterValidation;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@RegisterValidation(groups = {InsertGroup.class})
public class RegisterUserDto {
    private Long userId;
    @NotBlank(groups = {InsertGroup.class})
    @Email(groups = {InsertGroup.class})
    private String email;
    @NotBlank(groups = {InsertGroup.class})
    private String fullName;
    @NotBlank(groups = {InsertGroup.class})
    @Length(min = 6, max = 20)
    private String phoneNumber;
    @NotBlank(groups = {InsertGroup.class})
    private String password;
    @NotBlank(groups = {InsertGroup.class})
    private String confirmPassword;
    public RegisterUserDto(UserModel userModel) {
        userId =userModel.getId();
        email = userModel.getEmail();
        fullName = userModel.getFullName();
        phoneNumber = userModel.getPhoneNumber();
    }
}
