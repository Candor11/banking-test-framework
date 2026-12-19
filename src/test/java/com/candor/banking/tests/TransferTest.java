package com.candor.banking.tests;

import static org.testng.Assert.assertEquals;

import java.math.BigDecimal;

import com.candor.banking.pages.AccountsPage;
import com.candor.banking.pages.OpenAccountPage;
import com.candor.banking.pages.TransferPage;
import org.testng.annotations.Test;

public class TransferTest extends BaseTest {

    @Test(description = "Transferred money is added to the receiving account")
    public void transferIncreasesReceivingBalance() {
        AccountsPage accounts = logInAsDemoUser();
        // A brand new account, so other people using the demo site do not change its balance.
        OpenAccountPage opened = accounts.goToOpenAccount().openSavingsAccount();
        String newId = opened.newAccountId();
        BigDecimal before = accounts.showOverview().balanceOf(newId);

        TransferPage transfer = accounts.goToTransfer().transferInto(newId, "25");
        assertEquals(transfer.resultHeading(), "Transfer Complete!");

        BigDecimal after = accounts.showOverview().balanceOf(newId);
        assertEquals(after, before.add(new BigDecimal("25.00")));
    }
}
