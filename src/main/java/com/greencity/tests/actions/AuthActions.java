package com.greencity.tests.actions;

import com.greencity.tests.pages.SignInPage;
import com.greencity.tests.params.SignInCredentials;

public class AuthActions {

    private final SignInPage page;

    public AuthActions(SignInPage page) {
        this.page = page;
    }

    public void openAndPrepare() {
        page.openHomePage();
        page.openSignInIfPresent();
    }

    public void signIn(SignInCredentials credentials) {
        page.enterEmail(credentials.getEmail());
        page.enterPassword(credentials.getPassword());
        page.clickSubmitJs();
    }

    public void signOutIfNeeded() {
        page.logoutIfSignedIn();
    }

    public SignInPage getPage() {
        return page;
    }
}
