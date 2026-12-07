package org.todo;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.junit.jupiter.api.Test;
import org.todo.pageobjects.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class TodoCreationTest {


    static final String USER_LOGIN = "kuba@wp.pl";
    static final String USER_PASS = "qwerty" ;


    LoginFormEl loginFormEl = new LoginFormEl();
    NewTodoForm newTodo = new NewTodoForm();
    TodoListEl todoListEl = new TodoListEl();
    BarearToken token = new BarearToken();
    TodoAutomateApp app = new TodoAutomateApp();


    @Test
    public void userCanCreateNewTodo() {
        String todoName = "Umyj okna!!!";

        Playwright playwright = Playwright.create();
        Browser chromium = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );
        Page page = chromium.newPage();
        app.openLoginPage(page);

        loginFormEl.enterLogin(page, USER_LOGIN);
        loginFormEl.enterPassword(page, USER_PASS);
        loginFormEl.submit(page);

        newTodo.enterTodoName(page, todoName);
        newTodo.submit(page);
        todoListEl.checkTodoDisplayed(page, todoName);

        page.close();
        chromium.close();
    }


}
