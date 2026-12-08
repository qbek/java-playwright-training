package org.todo.pageobjects;

import com.microsoft.playwright.Page;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.playwright.PlaywrightSerenity;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BarearToken {
    private static final String TOKEN_INFO_ELEMENT = ".token-info";

    @Step
    public void checkTokenVisible() {
        //        PlaywrightAssertions.assertThat(page.locator(".token-info")).isVisible();
        assertThat(getPage().locator(TOKEN_INFO_ELEMENT)).isVisible();
    }

    private Page getPage() {
        return PlaywrightSerenity.getCurrentPage();
    }
}
