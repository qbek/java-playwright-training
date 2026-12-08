package org.todo.pageobjects;

import com.microsoft.playwright.Page;
import net.serenitybdd.playwright.PlaywrightSerenity;

public class BasePageObject {

    protected Page getPage() {
        return PlaywrightSerenity.getCurrentPage();
    }
}
