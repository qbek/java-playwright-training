package org.todo.pageobjects;

import com.microsoft.playwright.Page;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.Serenity;

public class NewTodoForm {

    private static final String NEW_TODO_NAME_INPUT_ELEMENT = "#todo-title";

    @Step
    public void enterTodoName(String name) {
        getPage().locator(NEW_TODO_NAME_INPUT_ELEMENT).fill(name);
    }

    @Step
    public void submit() {
        getPage().locator(NEW_TODO_NAME_INPUT_ELEMENT).press("Enter");
    }

    private Page getPage() {
        return Serenity.sessionVariableCalled("page");
    }
}
