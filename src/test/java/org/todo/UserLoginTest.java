package org.todo;

import org.junit.jupiter.api.Test;

import static org.todo.data.Environment.USER_LOGIN;
import static org.todo.data.Environment.USER_PASS;

public class UserLoginTest extends BaseTestSetup {

    @Test
    public void userCanLoginToTheApp() {
        precondition.appIsOpened();
        actions.userSingInToApp(USER_LOGIN, USER_PASS);
        validations.userCheckIsSingIn();
    }

}
