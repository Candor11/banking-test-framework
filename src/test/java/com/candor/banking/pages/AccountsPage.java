package com.candor.banking.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountsPage extends BasePage {
    private final By heading = By.cssSelector("#showOverview h1.title");
    private final By logoutLink = By.linkText("Log Out");

    public AccountsPage(WebDriver driver) {
        super(driver);
    }

    public String heading() {
        return visible(heading).getText();
    }

    public boolean isLoggedIn() {
        return visible(logoutLink).isDisplayed();
    }
}
