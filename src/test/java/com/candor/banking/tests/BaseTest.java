package com.candor.banking.tests;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import com.candor.banking.Config;
import com.candor.banking.pages.AccountsPage;
import com.candor.banking.pages.LoginPage;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/** Opens a fresh browser before each test. Saves a screenshot if the test fails. */
public abstract class BaseTest {
    protected WebDriver driver;

    @BeforeMethod
    public void openBrowser() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1366,768");
        if (Boolean.getBoolean("headless")) {
            options.addArguments("--headless=new");
        }
        driver = new ChromeDriver(options);
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser(ITestResult result) {
        if (driver == null) {
            return;
        }
        try {
            if (result.getStatus() == ITestResult.FAILURE) {
                saveScreenshot(result.getName());
            }
        } finally {
            driver.quit();
        }
    }

    protected AccountsPage logInAsDemoUser() {
        return new LoginPage(driver)
                .open(Config.get("base.url"))
                .loginAs(Config.get("demo.username"), Config.get("demo.password"));
    }

    private void saveScreenshot(String testName) {
        Path file = Path.of("target", "screenshots", testName + ".png");
        try {
            Files.createDirectories(file.getParent());
            byte[] image = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Files.write(file, image);
            Allure.addAttachment("Screenshot", "image/png", new ByteArrayInputStream(image), ".png");
            System.out.println("Screenshot saved: " + file.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("Could not save screenshot: " + e.getMessage());
        }
    }
}
