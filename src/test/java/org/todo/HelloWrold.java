package org.todo;

import com.github.javafaker.Faker;
import com.microsoft.playwright.*;
import org.junit.jupiter.api.Test;

import java.util.Locale;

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

    @Test
    public void fakerExamples() {
        var faker = Faker.instance(Locale.GERMAN);

        System.out.println(faker.address().city());
        System.out.println(faker.address().fullAddress());
        System.out.println(faker.beer().style());

        System.out.println(faker.numerify("EL ###P#"));
        System.out.println(faker.letterify("123 sakdh ???"));

        System.out.println(faker.bothify("EL ##??#", true));
    }
}

