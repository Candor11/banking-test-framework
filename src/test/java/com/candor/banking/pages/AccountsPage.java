package com.candor.banking.pages;

import java.math.BigDecimal;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** The page shown after login, with the menu and the list of accounts. */
public class AccountsPage extends BasePage {
    private final By heading = By.cssSelector("#showOverview h1.title");
    private final By logoutLink = By.linkText("Log Out");

    public AccountsPage(WebDriver driver) {
        super(driver);
    }

    public String heading() {
        return text(heading);
    }

    public boolean isLoggedIn() {
        return visible(logoutLink).isDisplayed();
    }

    public AccountsPage showOverview() {
        click(By.linkText("Accounts Overview"));
        return this;
    }

    public BigDecimal balanceOf(String accountId) {
        By cell = By.xpath("//table[@id='accountTable']//tr[td/a[text()='" + accountId + "']]/td[2]");
        return new BigDecimal(text(cell).replace("$", "").replace(",", ""));
    }

    public OpenAccountPage goToOpenAccount() {
        click(By.linkText("Open New Account"));
        return new OpenAccountPage(driver);
    }

    public TransferPage goToTransfer() {
        click(By.linkText("Transfer Funds"));
        return new TransferPage(driver);
    }

    public BillPayPage goToBillPay() {
        click(By.linkText("Bill Pay"));
        return new BillPayPage(driver);
    }
}
