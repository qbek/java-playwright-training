package org.todo.pageobjects;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.LocatorAssertions;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class TodoListEl {
    private static final String TODO_LIST_ELEMENT = "#todo-list";

    public void checkTodoDisplayed(Page page, String name) {
        assertThat(page.locator(TODO_LIST_ELEMENT)).containsText(name);
    }
}
