package org.todo;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.junit.jupiter.api.Test;
import org.todo.pageobjects.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

//import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class UserLoginTest {

    static final String USER_LOGIN = "kuba@wp.pl";
    static final String USER_PASS = "qwerty" ;


    LoginFormEl loginFormEl = new LoginFormEl();
    NewTodoForm newTodo = new NewTodoForm();
    BarearToken token = new BarearToken();
    TodoAutomateApp app = new TodoAutomateApp();

    @Test
    public void userCanLoginToTheApp() {
        Playwright playwright = Playwright.create();
        Browser chromium = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );
        Page page = chromium.newPage();
        app.openLoginPage(page);
        loginFormEl.enterLogin(page, USER_LOGIN);
        loginFormEl.enterPassword(page, USER_PASS);
        loginFormEl.submit(page);
        token.checkTokenVisible(page);
        page.close();
        chromium.close();
    }

}
