package com.greencity.tests;

import com.greencity.tests.actions.AuthActions;
import com.greencity.tests.params.SignInCredentials;
import com.greencity.tests.params.SignInCredentialsRepository;
import com.greencity.tests.pages.SignInPage;
import com.greencity.tests.extensions.TestLoggerExtension;
import org.hamcrest.CoreMatchers;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(TestLoggerExtension.class)
public class GreenCitySigninTest extends TestRunner {

    private AuthActions auth;
    private SignInPage page;

    @BeforeEach
    public void setupTest() {
        page = new SignInPage(getDriver(), getWait(), getJs());
        auth = new AuthActions(page);
        auth.openAndPrepare();
    }

    @AfterEach
    public void tearDownTest() {
        auth.signOutIfNeeded();
    }

    @Test
    @DisplayName("1. Перевірка заголовку сторінки")
    public void verifyTitle() {
        Assertions.assertEquals("Зручний сервіс pick-up від УБС — Швидка допомога з переробкою", page.getTitle());
    }

    @Test
    @DisplayName("2. Перевірка елементів UI у формі входу (UA)")
    public void verifySigninPopupElements() {
        assertThat(page.getWelcomeText(), CoreMatchers.is("З поверненням!"));
        assertThat(page.getSignInDetailsText(), CoreMatchers.is("Будь ласка, внесiть свої дані для входу."));
        assertThat(page.getEmailLabelText(), CoreMatchers.is("Електронна пошта"));
    }

    @ParameterizedTest(name = "Вхід з незареєстрованими даними: {0}")
    @MethodSource("com.greencity.tests.params.SignInCredentialsRepository#unregisteredUsers")
    @DisplayName("3. Вхід з незареєстрованим користувачем (негативний)")
    public void signIn_UnregisteredUser(SignInCredentials credentials) {
        auth.signIn(credentials);
        assertThat(page.getGeneralErrorText(), CoreMatchers.is("Введено невірний email або пароль"));
    }

    @ParameterizedTest(name = "Вхід з невалідним email: {0}")
    @MethodSource("com.greencity.tests.params.SignInCredentialsRepository#invalidEmails")
    @DisplayName("4. Вхід з невалідним форматом Email (негативний)")
    public void signIn_InvalidEmailFormat(String email, String message) {
        page.enterEmail(email);
        page.clickWelcomeText();
        assertThat(page.getEmailErrorText(), CoreMatchers.is(message));
    }

    @ParameterizedTest(name = "Вхід з невалідним паролем (довжина): {0}")
    @MethodSource("com.greencity.tests.params.SignInCredentialsRepository#invalidPasswordLengths")
    @DisplayName("5a. Вхід з невалідним форматом пароля (довжина)")
    public void signIn_InvalidPasswordLength(String password, String expectedDetailedErrorMessage) {
        page.enterEmail("test@greencity.com");
        page.enterPassword(password);
        page.enterEmail("test@greencity.com"); // trigger blur
        assertThat(page.getPasswordErrorText(), CoreMatchers.is(expectedDetailedErrorMessage));
    }

    @ParameterizedTest(name = "Вхід з невалідним паролем (символи): {0}")
    @MethodSource("com.greencity.tests.params.SignInCredentialsRepository#invalidPasswordSymbols")
    @DisplayName("5b. Вхід з невалідним форматом пароля (символи, submit)")
    public void signIn_InvalidPasswordSubmit(String password, String expectedGeneralErrorMessage) {
        page.enterEmail("test@greencity.com");
        page.enterPassword(password);
        page.clickSubmit();
        assertThat(page.getGeneralErrorText(), CoreMatchers.is(expectedGeneralErrorMessage));
    }

    @Test
    @DisplayName("6. Вхід з порожніми полями (негативний)")
    public void signIn_EmptyFields() {
        page.enterEmail("");
        page.enterPassword("");
        page.clickWelcomeText();
        assertThat(page.getEmailErrorText(), CoreMatchers.is("Введіть пошту."));
        assertThat(page.getPasswordErrorText(), CoreMatchers.is("Це поле є обов'язковим"));
    }

    @ParameterizedTest(name = "Вхід з валідними даними: {0}")
    @MethodSource("com.greencity.tests.params.SignInCredentialsRepository#positiveCredentials")
    @DisplayName("7. Вхід з валідними даними (позитивний)")
    public void signIn_Positive(SignInCredentials credentials) {
        auth.signIn(credentials);
        boolean vanished = page.waitForSignInButtonInvisibility();
        assertTrue(vanished, "Кнопка 'Sign In' повинна зникнути після успішного входу для користувача: " + credentials.getEmail());
    }
}