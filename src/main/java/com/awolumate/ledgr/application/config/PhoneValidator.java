package com.awolumate.ledgr.application.config;

import com.google.i18n.phonenumbers.NumberParseException;
import com.google.i18n.phonenumbers.PhoneNumberUtil;
import com.google.i18n.phonenumbers.Phonenumber;

public class PhoneValidator {

    private static final PhoneNumberUtil phoneUtil =
            PhoneNumberUtil.getInstance();

    public static boolean isValid(String phone, String countryCode) {
        try {
            Phonenumber.PhoneNumber number =
                    phoneUtil.parse(phone, countryCode);

            return phoneUtil.isValidNumber(number);

        } catch (NumberParseException e) {
            return false;
        }
    }

    public static String format(String phone, String countryCode) {
        try {
            Phonenumber.PhoneNumber number =
                    phoneUtil.parse(phone, countryCode);

            if (!phoneUtil.isValidNumber(number)) {
                throw new IllegalArgumentException("Invalid phone number");
            }

            return phoneUtil.format(
                    number,
                    PhoneNumberUtil.PhoneNumberFormat.E164
            );

        } catch (NumberParseException e) {
            throw new IllegalArgumentException("Invalid phone number");
        }
    }
}