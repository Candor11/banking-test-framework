package com.candor.banking.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TransferPage extends BasePage {
    private final By amount = By.id("amount");
    private final By fromAccount = By.id("fromAccountId");
    private final By toAccount = By.id("toAccountId");
    private final By transferButton = By.cssSelector("#transferForm input[type='submit']");
    private final By resultHeading = By.cssSelector("#showResult h1.title");

    public TransferPage(WebDriver driver) {
        super(driver);
    }

    /** Sends money into the given account from any other account. */
    public TransferPage transferInto(String targetId, String value) {
        dropDown(toAccount).selectByVisibleText(targetId);
        String sourceId = dropDown(fromAccount).getOptions().stream()
                .map(option -> option.getText().trim())
                .filter(id -> !id.equals(targetId))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Need a second account to transfer from"));
        dropDown(fromAccount).selectByVisibleText(sourceId);
        type(amount, value);
        click(transferButton);
        return this;
    }

    public String resultHeading() {
        return text(resultHeading);
    }
}
