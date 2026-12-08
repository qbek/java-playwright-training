package org.todo;

import org.junit.jupiter.api.Test;

public class TodoCreationTest extends BaseTestSetup {

    @Test
    public void userCanCreateNewTodo() {
        String todoName = "Umyj okna!!!";
        app.openLoginPage(page);
        loginFormEl.enterLogin(page, USER_LOGIN);
        loginFormEl.enterPassword(page, USER_PASS);
        loginFormEl.submit(page);
        newTodo.enterTodoName(page, todoName);
        newTodo.submit(page);
        todoListEl.checkTodoDisplayed(page, todoName);
    }
}
