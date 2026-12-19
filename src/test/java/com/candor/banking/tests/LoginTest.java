package com.candor.banking.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import com.candor.banking.Config;
import com.candor.banking.pages.AccountsPage;
import com.candor.banking.pages.LoginPage;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(description = "A valid user reaches the Accounts Overview page")
    public void validUserCanLogIn() {
        AccountsPage accounts = new LoginPage(driver)
                .open(Config.get("base.url"))
                .loginAs(Config.get("demo.username"), Config.get("demo.password"));

        assertEquals(accounts.heading(), "Accounts Overview");
        assertTrue(accounts.isLoggedIn(), "Log Out link should be shown");
    }
}
