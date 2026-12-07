package org.todo.pageobjects;

import com.microsoft.playwright.Page;

public class NewTodoForm {

    private static final String NEW_TODO_NAME_INPUT_ELEMENT = "#todo-title";

    public void enterTodoName(Page page, String name) {
        page.locator(NEW_TODO_NAME_INPUT_ELEMENT).fill(name);
    }

    public void submit(Page page) {
        page.locator(NEW_TODO_NAME_INPUT_ELEMENT).press("Enter");
    }
}
