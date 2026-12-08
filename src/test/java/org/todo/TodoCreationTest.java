package org.todo;

import org.junit.jupiter.api.Test;

import static org.todo.data.Environment.USER_LOGIN;
import static org.todo.data.Environment.USER_PASS;

public class TodoCreationTest extends BaseTestSetup {

    @Test
    public void userCanCreateNewTodo() {
        String todoName = "Umyj okna!!!";

        precondition.userIsLogedIn(USER_LOGIN, USER_PASS);
        actions.userCreatesNewTodo(todoName);
        validations.userChecksTodoCreated(todoName);

    }
}
