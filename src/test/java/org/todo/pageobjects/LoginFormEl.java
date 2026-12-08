package org.todo.pageobjects;

import com.microsoft.playwright.Page;
import net.serenitybdd.annotations.Step;

public class LoginFormEl {

    private static final String EMAIL_ELEMENT = "#login-email";
    private static final String PASSWORD_ELEMENT = "#login-password";
    private static final String SINGIN_BUTTON_ELEMENT = "#login-form button";

    @Step("User enters {1} as login")
    public void enterLogin(Page page, String login) {
        page.locator(EMAIL_ELEMENT).fill(login);
    }

    @Step("User enters {1} as password")
    public void enterPassword(Page page, String password) {
        page.locator(PASSWORD_ELEMENT).fill(password);
    }

    @Step("User submits form")
    public void submit(Page page) {
        page.locator(SINGIN_BUTTON_ELEMENT).click();
    }
}
