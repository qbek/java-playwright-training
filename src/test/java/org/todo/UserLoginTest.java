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


    @Test
    public void userCanLoginToTheApp() {
        Playwright playwright = Playwright.create();
        Browser chromium = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );
        Page page = chromium.newPage();
        page.navigate("http://185.193.115.110:2137/");
//        <selector>.<akcja>
        page.locator("#login-email").fill("kuba@wp.pl");
        page.locator("#login-password").fill("qwerty");
        page.locator("#login-form button").click();
//        PlaywrightAssertions.assertThat(page.locator(".token-info")).isVisible();
        assertThat(page.locator(".token-info")).isVisible();
        page.close();
        chromium.close();
    }
}
