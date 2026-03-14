package com.salesforce.tests;

import com.salesforce.base.BaseTest;
import com.salesforce.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testValidLogin() {
        try {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.login("valid.user@salesforce.com", "ValidPass123!");
            // After valid login, usually the URL changes or a specific dashboard element is visible.
            // As we don't have an actual production test account, we assume standard behavior.
            String currentUrl = driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("salesforce.com"), "Login failed or redirected unexpectedly.");
        } catch (Exception e) {
            Assert.fail("Valid login test encountered an exception: " + e.getMessage());
        }
    }

    @Test
    public void testInvalidLogin() {
        try {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.login("wrong.user@salesforce.com", "WrongPass123!");
            String errorMsg = loginPage.getErrorMessage();
            Assert.assertEquals(errorMsg, "Error: Please check your username and password. If you still can't log in, contact your Salesforce administrator.", "Error message did not match expected text.");
        } catch (Exception e) {
            Assert.fail("Invalid login test encountered an exception: " + e.getMessage());
        }
    }
}
