package org.todo.pageobjects;

import net.serenitybdd.annotations.Step;
import org.todo.data.Environment;

public class TodoAutomateApp extends BasePageObject {

    @Step
    public void openLoginPage() {
        getPage().navigate(Environment.APP_URL);
    }
}
