package org.todo.pageobjects;

import net.serenitybdd.annotations.Step;

public class LoginFormEl extends BasePageObject {

    private static final String EMAIL_ELEMENT = "#login-email";
    private static final String PASSWORD_ELEMENT = "#login-password";
    private static final String SINGIN_BUTTON_ELEMENT = "#login-form button";

    @Step("User enters {0} as login")
    public void enterLogin(String login) {
        getPage().locator(EMAIL_ELEMENT).fill(login);
    }

    @Step("User enters {0} as password")
    public void enterPassword(String password) {
        getPage().locator(PASSWORD_ELEMENT).fill(password);
    }

    @Step("User submits form")
    public void submit() {
        getPage().locator(SINGIN_BUTTON_ELEMENT).click();
    }
}
