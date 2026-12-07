package org.todo.pageobjects;

import com.microsoft.playwright.Page;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BarearToken {
    private static final String TOKEN_INFO_ELEMENT = ".token-info";

    public void checkTokenVisible(Page page) {
        //        PlaywrightAssertions.assertThat(page.locator(".token-info")).isVisible();
        assertThat(page.locator(TOKEN_INFO_ELEMENT)).isVisible();
    }
}
