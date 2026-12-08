package org.todo;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import net.serenitybdd.playwright.PlaywrightSerenity;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.todo.pageobjects.*;
import org.todo.steps.Actions;
import org.todo.steps.Precondition;
import org.todo.steps.Validations;

@ExtendWith(SerenityJUnit5Extension.class)
public class BaseTestSetup {
    Page page;
    Browser chromium;

    @Steps
    Precondition precondition;
    @Steps
    Actions actions;
    @Steps
    Validations validations;


    @BeforeEach
    public void browserSetup() {
        Playwright playwright = Playwright.create();
        chromium = playwright.chromium().launch();
        page = chromium.newPage();
        PlaywrightSerenity.registerPage(page);
//        Serenity.setSessionVariable("page").to(page);
    }

    @AfterEach
    public void cleanup() {
        page.close();
        chromium.close();
    }
}
