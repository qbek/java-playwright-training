package org.todo;

import org.junit.jupiter.api.Test;

public class TodoCreationTest extends BaseTestSetup {

    @Test
    public void userCanCreateNewTodo() {
        String todoName = "Umyj okna!!!";
        app.openLoginPage();
        loginFormEl.enterLogin(USER_LOGIN);
        loginFormEl.enterPassword(USER_PASS);
        loginFormEl.submit();
        newTodo.enterTodoName(todoName);
        newTodo.submit();
        todoListEl.checkTodoDisplayed(todoName);
    }
}
