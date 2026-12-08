package org.todo;

import org.junit.jupiter.api.Test;

public class UserLoginTest extends BaseTestSetup {

    @Test
    public void userCanLoginToTheApp() {
        app.openLoginPage();
        loginFormEl.enterLogin(USER_LOGIN);
        loginFormEl.enterPassword(USER_PASS);
        loginFormEl.submit();
        token.checkTokenVisible();
    }
}
