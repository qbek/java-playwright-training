package org.todo.pageobjects;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.LocatorAssertions;
import net.serenitybdd.playwright.PlaywrightSerenity;

public class BasePageObject {

    protected Page getPage() {
        return PlaywrightSerenity.getCurrentPage();
    }

    protected LocatorAssertions.IsVisibleOptions getVisibleTimeout() {
        return new LocatorAssertions.IsVisibleOptions().setTimeout(30_000);
    }
}
