package org.todo.pageobjects;

import com.microsoft.playwright.Page;
import net.serenitybdd.annotations.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BarearToken {
    private static final String TOKEN_INFO_ELEMENT = ".token-info";

    @Step
    public void checkTokenVisible(Page page) {
        //        PlaywrightAssertions.assertThat(page.locator(".token-info")).isVisible();
        assertThat(page.locator(TOKEN_INFO_ELEMENT)).isVisible();
    }
}
