package org.todo.pageobjects;

import com.microsoft.playwright.Page;
import net.serenitybdd.annotations.Step;

public class NewTodoForm {

    private static final String NEW_TODO_NAME_INPUT_ELEMENT = "#todo-title";

    @Step
    public void enterTodoName(Page page, String name) {
        page.locator(NEW_TODO_NAME_INPUT_ELEMENT).fill(name);
    }

    @Step
    public void submit(Page page) {
        page.locator(NEW_TODO_NAME_INPUT_ELEMENT).press("Enter");
    }
}
