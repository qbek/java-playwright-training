package org.todo.pageobjects;

import net.serenitybdd.annotations.Step;

public class NewTodoForm extends BasePageObject {

    private static final String NEW_TODO_NAME_INPUT_ELEMENT = "#todo-title";

    @Step
    public void enterTodoName(String name) {
        getPage().locator(NEW_TODO_NAME_INPUT_ELEMENT).fill(name);
    }

    @Step
    public void submit() {
        getPage().locator(NEW_TODO_NAME_INPUT_ELEMENT).press("Enter");
    }

}
