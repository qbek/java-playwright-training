package org.todo.pageobjects;

import com.microsoft.playwright.Page;

public class TodoAutomateApp {
    private static final String APP_URL =  "http://185.193.115.110:2137/";

    public void openLoginPage(Page page) {
        page.navigate(APP_URL);
    }
}
