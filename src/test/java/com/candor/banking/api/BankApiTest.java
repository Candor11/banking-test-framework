package com.candor.banking.api;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.math.BigDecimal;

import com.candor.banking.Config;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class BankApiTest {
    private final BankApi api = new BankApi();
    private int customerId;
    private int firstAccountId;

    @BeforeClass
    public void findDemoCustomer() {
        customerId = login().then().statusCode(200).extract().path("id");
        firstAccountId = api.accountsOf(customerId).then().statusCode(200).extract().path("[0].id");
    }

    @Test(description = "Login returns the customer in the expected shape")
    public void loginReturnsCustomer() {
        login().then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/customer.json"));
    }

    @Test(description = "A wrong password is refused")
    public void wrongPasswordIsRefused() {
        api.login(Config.get("demo.username"), "not-the-password").then().statusCode(400);
    }

    @Test(description = "The account list has the expected fields and types")
    public void accountListMatchesSchema() {
        api.accountsOf(customerId).then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/accounts.json"));
    }

    @Test(description = "Asking for an account that does not exist gives an error")
    public void unknownAccountIsRejected() {
        api.account(999999999).then().statusCode(400);
    }

    @Test(description = "A newly opened account appears in the customer's list")
    public void newAccountAppearsInList() {
        int newId = openAccount();

        assertTrue(api.accountsOf(customerId).jsonPath().getList("id", Integer.class).contains(newId));
    }

    @Test(description = "A transfer adds exactly that amount to the receiving account")
    public void transferAddsMoney() {
        int newId = openAccount();
        BigDecimal before = balanceOf(newId);

        api.transfer(firstAccountId, newId, new BigDecimal("25.00")).then().statusCode(200);

        assertEquals(balanceOf(newId).compareTo(before.add(new BigDecimal("25.00"))), 0,
                "Balance should rise by 25");
    }

    private Response login() {
        return api.login(Config.get("demo.username"), Config.get("demo.password"));
    }

    private int openAccount() {
        return api.openSavingsAccount(customerId, firstAccountId)
                .then().statusCode(200).extract().path("id");
    }

    private BigDecimal balanceOf(int accountId) {
        return api.account(accountId).then().statusCode(200).extract().jsonPath()
                .getObject("balance", BigDecimal.class);
    }
}
