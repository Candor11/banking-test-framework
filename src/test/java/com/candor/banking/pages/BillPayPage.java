package com.candor.banking.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BillPayPage extends BasePage {
    private final By sendButton = By.cssSelector("#billpayForm input[type='button']");
    private final By resultHeading = By.cssSelector("#billpayResult h1.title");
    private final By paidTo = By.cssSelector("#billpayResult #payeeName");
    private final By paidAmount = By.cssSelector("#billpayResult #amount");

    public BillPayPage(WebDriver driver) {
        super(driver);
    }

    public BillPayPage fillPayee(String name) {
        field("payee.name", name);
        field("payee.address.street", "12 Test Street");
        field("payee.address.city", "Testville");
        field("payee.address.state", "TS");
        field("payee.address.zipCode", "100001");
        field("payee.phoneNumber", "5550100");
        return this;
    }

    public BillPayPage fillPayment(String account, String verifyAccount, String amount) {
        field("payee.accountNumber", account);
        field("verifyAccount", verifyAccount);
        field("amount", amount);
        return this;
    }

    public BillPayPage send() {
        click(sendButton);
        return this;
    }

    public String resultHeading() {
        return text(resultHeading);
    }

    public String paidTo() {
        return text(paidTo);
    }

    public String paidAmount() {
        return text(paidAmount);
    }

    public String error(String id) {
        return text(By.id("validationModel-" + id));
    }

    private void field(String name, String value) {
        type(By.name(name), value);
    }
}
