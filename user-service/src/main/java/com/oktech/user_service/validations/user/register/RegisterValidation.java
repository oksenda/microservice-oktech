package com.oktech.user_service.validations.user.register;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = RegisterValidator.class)
public @interface RegisterValidation {
    String message() default "register not valid";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
