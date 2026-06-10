package com.bajaj.bfhl.service;

import com.bajaj.bfhl.config.UserProperties;
import com.bajaj.bfhl.dto.BfhlRequest;
import com.bajaj.bfhl.dto.BfhlResponse;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

@Service
public class BfhlServiceImpl implements BfhlService {

    private static final Pattern INTEGER_PATTERN = Pattern.compile("^[+-]?\\d+$");
    private static final Pattern ALPHABET_PATTERN = Pattern.compile("^[A-Za-z]+$");

    private final UserProperties userProperties;

    public BfhlServiceImpl(UserProperties userProperties) {
        this.userProperties = userProperties;
    }

    @Override
    public BfhlResponse process(BfhlRequest request) {
        List<String> evenNumbers = new ArrayList<>();
        List<String> oddNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        StringBuilder alphabeticalCharacters = new StringBuilder();
        BigInteger sum = BigInteger.ZERO;

        for (Object item : request.data()) {
            String value = String.valueOf(item);

            if (isInteger(value)) {
                BigInteger number = new BigInteger(value);
                sum = sum.add(number);
                if (number.mod(BigInteger.TWO).equals(BigInteger.ZERO)) {
                    evenNumbers.add(value);
                } else {
                    oddNumbers.add(value);
                }
            } else if (isAlphabet(value)) {
                alphabets.add(value.toUpperCase(Locale.ROOT));
                alphabeticalCharacters.append(value);
            } else {
                specialCharacters.add(value);
            }
        }

        return new BfhlResponse(
                true,
                buildUserId(),
                userProperties.email(),
                userProperties.rollNumber(),
                oddNumbers,
                evenNumbers,
                alphabets,
                specialCharacters,
                sum.toString(),
                buildAlternatingReverseString(alphabeticalCharacters)
        );
    }

    private boolean isInteger(String value) {
        return value != null && INTEGER_PATTERN.matcher(value).matches();
    }

    private boolean isAlphabet(String value) {
        return value != null && ALPHABET_PATTERN.matcher(value).matches();
    }

    private String buildUserId() {
        String normalizedName = userProperties.fullName()
                .trim()
                .toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "_")
                .replaceAll("^_+|_+$", "");
        return normalizedName + "_" + userProperties.dob();
    }

    private String buildAlternatingReverseString(StringBuilder characters) {
        StringBuilder reversed = new StringBuilder(characters).reverse();
        StringBuilder result = new StringBuilder(reversed.length());

        for (int index = 0; index < reversed.length(); index++) {
            char character = reversed.charAt(index);
            if (index % 2 == 0) {
                result.append(Character.toUpperCase(character));
            } else {
                result.append(Character.toLowerCase(character));
            }
        }

        return result.toString();
    }
}
