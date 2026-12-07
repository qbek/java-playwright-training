package org.todo;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

//import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class UserLoginTest {

    static final String APP_URL =  "http://185.193.115.110:2137/";
    static final String EMAIL_ELEMENT = "#login-email";
    static final String PASSWORD_ELEMENT = "#login-password";
    static final String SINGIN_BUTTON_ELEMENT = "#login-form button";
    static final String TOKEN_INFO_ELEMENT = ".token-info";

    static final String USER_LOGIN = "kuba@wp.pl";
    static final String USER_PASS = "qwerty" ;

    @Test
    public void userCanLoginToTheApp() {
        Playwright playwright = Playwright.create();
        Browser chromium = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );
        Page page = chromium.newPage();
        page.navigate(APP_URL);
//        <selector>.<akcja>
        page.locator(EMAIL_ELEMENT).fill(USER_LOGIN);
        page.locator(PASSWORD_ELEMENT).fill(USER_PASS);
        page.locator(SINGIN_BUTTON_ELEMENT).click();
//        PlaywrightAssertions.assertThat(page.locator(".token-info")).isVisible();
        assertThat(page.locator(TOKEN_INFO_ELEMENT)).isVisible();
        page.close();
        chromium.close();
    }
}
