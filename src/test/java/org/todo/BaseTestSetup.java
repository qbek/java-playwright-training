package org.todo;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.todo.pageobjects.*;

public class BaseTestSetup {
    static final String USER_LOGIN = "kuba@wp.pl";
    static final String USER_PASS = "qwerty" ;

    Page page;
    Browser chromium;

    LoginFormEl loginFormEl = new LoginFormEl();
    NewTodoForm newTodo = new NewTodoForm();
    BarearToken token = new BarearToken();
    TodoAutomateApp app = new TodoAutomateApp();
    TodoListEl todoListEl = new TodoListEl();

    @BeforeEach
    public void browserSetup() {
        Playwright playwright = Playwright.create();
        chromium = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );
        page = chromium.newPage();
    }

    @AfterEach
    public void cleanup() {
        page.close();
        chromium.close();
    }
}
