package org.todo.pageobjects;

import net.serenitybdd.annotations.Step;

public class TodoAutomateApp extends BasePageObject {
    private static final String APP_URL =  "http://185.193.115.110:2137/";

    @Step
    public void openLoginPage() {
        getPage().navigate(APP_URL);
    }
}
