package com.greencity.tests.params;

import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

public class SignInCredentialsRepository {

    public static Stream<Arguments> unregisteredUsers() {
        return Stream.of(
                Arguments.of(new SignInCredentials("samplestest@greencity.com", "weyt3$Guew^")),
                Arguments.of(new SignInCredentials("nonexistent@example.com", "WrongPassword123!"))
        );
    }

    public static Stream<Arguments> invalidEmails() {
        return Stream.of(
                Arguments.of("samplestesgreencity.com", "Перевірте коректність введеної електронної адреси"),
                Arguments.of("test@.com", "Перевірте коректність введеної електронної адреси"),
                Arguments.of("@domain.com", "Перевірте коректність введеної електронної адреси")
        );
    }

    public static Stream<Arguments> invalidPasswordLengths() {
        String msg = "Пароль повинен мати від 8 до 20 символів без пробілів, містити хоча б один символ латинського алфавіту верхнього (A-Z) та нижнього регістру (a-z), число (0-9) та спеціальний символ (~`!@#$%^&*()+=_-{}[]|:;”’?/<>,.)";
        return Stream.of(
                Arguments.of("123", msg),
                Arguments.of("short", msg)
        );
    }

    public static Stream<Arguments> invalidPasswordSymbols() {
        return Stream.of(
                Arguments.of("ValidPass1", "Введено невірний email або пароль")
        );
    }

    public static Stream<Arguments> positiveCredentials() {
        return Stream.of(
                Arguments.of(new SignInCredentials("Typicm@gmail.com", "wM1&rsX9!u"))
        );
    }
}
