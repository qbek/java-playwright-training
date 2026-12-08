package org.todo.steps;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.annotations.Steps;
import org.todo.pageobjects.LoginFormEl;
import org.todo.pageobjects.NewTodoForm;

public class Actions {

    @Steps
    LoginFormEl loginFormEl;

    @Steps
    NewTodoForm newTodo;

    @Step
    public void userSingInToApp(String userLogin, String userPass) {
        loginFormEl.enterLogin(userLogin);
        loginFormEl.enterPassword(userPass);
        loginFormEl.submit();
    }

    @Step
    public void userCreatesNewTodo(String todoName) {
        newTodo.enterTodoName(todoName);
        newTodo.submit();
    }

    public void userCompletesTodo(String todoName) {
        
    }
}
