package org.todo;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.Test;

public class HelloWrold {

    @Test
    public void helloWorld() {
        Playwright playwright = Playwright.create();
        //domyślnie Playwroght działa w trybie headless
//        Browser browser = playwright.chromium().launch();
        Browser browser = playwright.firefox().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );
        Page page = browser.newContext().newPage();
        page.navigate("https://google.com");

        page.close();
        browser.close();
    }
}

