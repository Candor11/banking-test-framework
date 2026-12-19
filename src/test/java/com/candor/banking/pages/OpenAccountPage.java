package com.candor.banking.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OpenAccountPage extends BasePage {
    private final By accountType = By.id("type");
    private final By fromAccount = By.id("fromAccountId");
    private final By openButton = By.cssSelector("#openAccountForm input[type='button']");
    private final By resultHeading = By.cssSelector("#openAccountResult h1.title");
    private final By newAccountId = By.id("newAccountId");

    public OpenAccountPage(WebDriver driver) {
        super(driver);
    }

    public OpenAccountPage openSavingsAccount() {
        dropDown(accountType).selectByVisibleText("SAVINGS");
        dropDown(fromAccount);
        click(openButton);
        return this;
    }

    public String resultHeading() {
        return text(resultHeading);
    }

    public String newAccountId() {
        return text(newAccountId);
    }
}
