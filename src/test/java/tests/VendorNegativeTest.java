package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.VendorNegativePage;

public class VendorNegativeTest extends BaseTest {

    @Test
    public void testTC04_NegativeFormValidation() {
        // Step 1: Login using procurement persona
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickPersonaLogin();

        // Step 2: Navigate to New Vendor registration page
        driver.get(BASE_URL + "/vendors/new");

        // Step 3: Attempt to submit without filling any details
        VendorNegativePage negativePage = new VendorNegativePage(driver);
        negativePage.clickSubmitWithoutFilling();

        // Step 4: Verify validation error is displayed OR user stays on the registration page
        boolean errorShown = negativePage.isErrorDisplayed();
        String currentUrl = driver.getCurrentUrl();

        boolean validationPassed = errorShown || currentUrl.contains("/register") || currentUrl.contains("/new");
        Assert.assertTrue(validationPassed, "Negative test failed: App allowed submission with blank fields!");
    }
}
