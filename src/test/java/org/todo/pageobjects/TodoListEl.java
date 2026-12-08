package org.todo.pageobjects;

import net.serenitybdd.annotations.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class TodoListEl extends BasePageObject {
    private static final String TODO_LIST_ELEMENT = "#todo-list";

    @Step
    public void checkTodoDisplayed(String name) {
        assertThat(getPage().locator(TODO_LIST_ELEMENT)).containsText(name);
    }
}
