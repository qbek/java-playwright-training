package org.todo.steps;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.annotations.Steps;
import org.todo.pageobjects.TodoAutomateApp;

public class Precondition {

    @Steps
    TodoAutomateApp app;

    @Steps
    Actions actions;


    @Step
    public void appIsOpened() {
        app.openLoginPage();
    }

    @Step
    public void userIsLogedIn(String login, String pass) {
        appIsOpened();
        actions.userSingInToApp(login, pass);
    }

    @Step
    public void userHasTodoCreated(String todoName) {
        actions.userCreatesNewTodo(todoName);
    }

    public void userHasCompletedTodo() {
        userHasTodoCreated("sasfd");
//        actions.userCompletesTodo();
    }
}
