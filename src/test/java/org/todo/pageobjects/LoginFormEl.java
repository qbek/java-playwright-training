package org.todo.pageobjects;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class LoginFormEl {

    private static final String EMAIL_ELEMENT = "#login-email";
    private static final String PASSWORD_ELEMENT = "#login-password";
    private static final String SINGIN_BUTTON_ELEMENT = "#login-form button";

    public void enterLogin(Page page, String login) {
        page.locator(EMAIL_ELEMENT).fill(login);
    }
    public void enterPassword(Page page, String password) {
        page.locator(PASSWORD_ELEMENT).fill(password);
    }
    public void submit(Page page) {
        page.locator(SINGIN_BUTTON_ELEMENT).click();
    }
}
