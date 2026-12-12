package com.awolumate.ledgr.application;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

import com.awolumate.ledgr.application.config.PhoneValidator;

@Documented
@Constraint(validatedBy = PhoneValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidPhone {
    String message() default "Invalid phone number";
    String region() default "NG"; 
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}

