package com.candor.banking.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import com.candor.banking.pages.AccountsPage;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(description = "A valid user reaches the Accounts Overview page")
    public void validUserCanLogIn() {
        AccountsPage accounts = logInAsDemoUser();

        assertEquals(accounts.heading(), "Accounts Overview");
        assertTrue(accounts.isLoggedIn(), "Log Out link should be shown");
    }
}
