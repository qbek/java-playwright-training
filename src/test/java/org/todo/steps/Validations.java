package org.todo.steps;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.annotations.Steps;
import org.todo.pageobjects.BarearToken;
import org.todo.pageobjects.TodoListEl;

public class Validations {

    @Steps
    BarearToken token;

    @Steps
    TodoListEl todoListEl;

    @Step
    public void userCheckIsSingIn() {
        token.checkTokenVisible();
    }

    @Step
    public void userChecksTodoCreated(String todoName) {
        todoListEl.checkTodoDisplayed(todoName);
    }

    public void userChecksTodoCompleted(String todoName) {
        
    }
}
