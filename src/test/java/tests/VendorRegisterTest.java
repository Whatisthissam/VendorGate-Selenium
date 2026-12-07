package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.DashboardPage;
import pages.VendorRegisterPage;

public class VendorRegisterTest extends BaseTest {

    @Test
    public void testTC03_NewVendorRegistrationSubmission() {
        // Step 1: Login using persona
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickPersonaLogin();

        // Step 2: Navigate to New Vendor registration page
        driver.get(BASE_URL + "/vendors/new");

        // Step 3: Use the built-in auto-fill button and submit
        VendorRegisterPage vendorPage = new VendorRegisterPage(driver);
        vendorPage.autofillAndSubmit();

        // Step 4: Verify successful redirection
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/vendors"), "Vendor registration failed or did not redirect!");
    }
}
