package com.greencity.tests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SignInPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final JavascriptExecutor js;

    @FindBy(css = "a.ubs-header-sign-in")
    private WebElement signInButton;
    @FindBy(css = "#email")
    private WebElement emailInput;
    @FindBy(css = "#password")
    private WebElement passwordInput;
    @FindBy(css = "button.ubsStyle")
    private WebElement signInSubmitButton;
    @FindBy(css = ".alert-general-error")
    private WebElement generalErrorMessage;
    @FindBy(id = "pass-err-msg")
    private WebElement errorPasswordMessage;
    @FindBy(id = "email-err-msg")
    private WebElement errorEmailMessage;
    @FindBy(css = "li.ubs-user-name")
    private WebElement profileName;
    @FindBy(css = "li[aria-label='sign-out']")
    private WebElement logoutButton;
    @FindBy(css = "h1[_ngcontent-ng-c4235776424]")
    private WebElement welcomeText;
    @FindBy(css = "h2[_ngcontent-ng-c4235776424]")
    private WebElement signInDetailsText;
    @FindBy(css = "label[for='email']")
    private WebElement emailLabel;

    public SignInPage(WebDriver driver, WebDriverWait wait, JavascriptExecutor js) {
        this.driver = driver;
        this.wait = wait;
        this.js = js;
        PageFactory.initElements(driver, this);
    }

    public void openHomePage() {
        driver.get("https://www.greencity.cx.ua/#/ubs");
    }

    public void openSignInIfPresent() {
        try {
            if (isElementPresent(signInButton, 1)) {
                wait.until(ExpectedConditions.elementToBeClickable(signInButton)).click();
                wait.until(ExpectedConditions.elementToBeClickable(emailInput));
            }
        } catch (Exception e) {
            driver.navigate().refresh();
        }
    }

    public boolean isElementPresent(WebElement element, int seconds) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(seconds)).until(ExpectedConditions.visibilityOf(element));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOf(emailInput));
        emailInput.clear();
        emailInput.sendKeys(email);
    }

    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOf(passwordInput));
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    public void clickSubmitJs() {
        wait.until(ExpectedConditions.elementToBeClickable(signInSubmitButton));
        js.executeScript("arguments[0].click();", signInSubmitButton);
    }

    public void clickSubmit() {
        wait.until(ExpectedConditions.elementToBeClickable(signInSubmitButton)).click();
    }

    public String getGeneralErrorText() {
        wait.until(ExpectedConditions.visibilityOf(generalErrorMessage));
        return generalErrorMessage.getText();
    }

    public String getEmailErrorText() {
        wait.until(ExpectedConditions.visibilityOf(errorEmailMessage));
        return errorEmailMessage.getText();
    }

    public String getPasswordErrorText() {
        wait.until(ExpectedConditions.visibilityOf(errorPasswordMessage));
        return errorPasswordMessage.getText();
    }

    public boolean waitForSignInButtonInvisibility() {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("a.ubs-header-sign-in")));
    }

    public void logoutIfSignedIn() {
        try {
            if (isElementPresent(profileName, 1)) {
                wait.until(ExpectedConditions.elementToBeClickable(profileName)).click();
                wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
                wait.until(ExpectedConditions.visibilityOf(signInButton));
            }
        } catch (Exception e) {
            driver.navigate().refresh();
            try { wait.until(ExpectedConditions.visibilityOf(signInButton)); } catch (Exception ignored) {}
        }
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public String getWelcomeText() {
        wait.until(ExpectedConditions.visibilityOf(welcomeText));
        return welcomeText.getText();
    }

    public String getSignInDetailsText() {
        wait.until(ExpectedConditions.visibilityOf(signInDetailsText));
        return signInDetailsText.getText();
    }

    public String getEmailLabelText() {
        wait.until(ExpectedConditions.visibilityOf(emailLabel));
        return emailLabel.getText();
    }

    public void clickWelcomeText() {
        wait.until(ExpectedConditions.visibilityOf(welcomeText));
        welcomeText.click();
    }
}