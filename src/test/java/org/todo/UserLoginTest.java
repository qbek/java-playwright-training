package org.todo;

import org.junit.jupiter.api.Test;

public class UserLoginTest extends BaseTestSetup {

    @Test
    public void userCanLoginToTheApp() {
        app.openLoginPage(page);
        loginFormEl.enterLogin(page, USER_LOGIN);
        loginFormEl.enterPassword(page, USER_PASS);
        loginFormEl.submit(page);
        token.checkTokenVisible(page);
    }
}
