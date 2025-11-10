package com.greencity.tests.params;

public class SignInCredentials {
    private final String email;
    private final String password;

    public SignInCredentials(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public String getEmail() { return email; }
    public String getPassword() { return password; }

    @Override
    public String toString() {
        return "SignInCredentials{" +
                "email='" + email + '\'' +
                ", password='[PROTECTED]'}";
    }
}
