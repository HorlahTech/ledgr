package com.awolumate.ledgr.application.config;

import com.awolumate.ledgr.application.ValidPhone;
import com.awolumate.ledgr.application.exception.ViolatedException;
import com.google.i18n.phonenumbers.NumberParseException;
import com.google.i18n.phonenumbers.PhoneNumberUtil;
import com.google.i18n.phonenumbers.Phonenumber;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PhoneValidator implements ConstraintValidator<ValidPhone, String> {

    private static final PhoneNumberUtil phoneUtil = PhoneNumberUtil.getInstance();
    private String defaultRegion;

    @Override
    public void initialize(ValidPhone constraintAnnotation) {
        this.defaultRegion = constraintAnnotation.region();
    }

    public static String format(String phone, String countryCode) {
        try {
            Phonenumber.PhoneNumber number = phoneUtil.parse(phone, countryCode);

            if (!phoneUtil.isValidNumber(number)) {
                throw new IllegalArgumentException("Invalid phone number");
            }

            return phoneUtil.format(
                    number,
                    PhoneNumberUtil.PhoneNumberFormat.E164);

        } catch (NumberParseException e) {
            throw new ViolatedException("Invalid phone number");
        }
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        try {
            if (value == null || value.isBlank()) {
                throw new ViolatedException("Phone number cannot be empty");
            }
            Phonenumber.PhoneNumber number = phoneUtil.parse(value.trim(), defaultRegion);
            return phoneUtil.isValidNumber(number);

        } catch (NumberParseException e) {
            // return false;
            throw new ViolatedException("Invalid phone number");
        }

    }
}