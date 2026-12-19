package com.candor.banking.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import com.candor.banking.pages.OpenAccountPage;
import org.testng.annotations.Test;

public class AccountTest extends BaseTest {

    @Test(description = "A user can open a new savings account")
    public void userCanOpenSavingsAccount() {
        OpenAccountPage page = logInAsDemoUser().goToOpenAccount().openSavingsAccount();

        assertEquals(page.resultHeading(), "Account Opened!");
        assertTrue(page.newAccountId().matches("\\d+"), "A new account number should be shown");
    }
}
