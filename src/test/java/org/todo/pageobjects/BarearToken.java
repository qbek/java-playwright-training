package org.todo.pageobjects;

import net.serenitybdd.annotations.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BarearToken extends BasePageObject {
    private static final String TOKEN_INFO_ELEMENT = ".token-info";

    @Step
    public void checkTokenVisible() {
        //        PlaywrightAssertions.assertThat(page.locator(".token-info")).isVisible();
        assertThat(getPage().locator(TOKEN_INFO_ELEMENT)).isVisible(getVisibleTimeout());
    }
}
