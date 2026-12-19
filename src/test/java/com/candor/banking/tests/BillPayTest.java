package com.candor.banking.tests;

import static org.testng.Assert.assertEquals;

import com.candor.banking.pages.BillPayPage;
import org.testng.annotations.Test;

public class BillPayTest extends BaseTest {

    @Test(description = "A user can pay a bill")
    public void userCanPayBill() {
        BillPayPage page = logInAsDemoUser().goToBillPay()
                .fillPayee("Test Electricity")
                .fillPayment("12345", "12345", "10")
                .send();

        assertEquals(page.resultHeading(), "Bill Payment Complete");
        assertEquals(page.paidTo(), "Test Electricity");
        assertEquals(page.paidAmount(), "$10.00");
    }

    @Test(description = "Payment is stopped when the two account numbers differ")
    public void mismatchedAccountNumbersAreRejected() {
        BillPayPage page = logInAsDemoUser().goToBillPay()
                .fillPayee("Test Electricity")
                .fillPayment("12345", "54321", "10")
                .send();

        assertEquals(page.error("verifyAccount-mismatch"), "The account numbers do not match.");
    }
}
