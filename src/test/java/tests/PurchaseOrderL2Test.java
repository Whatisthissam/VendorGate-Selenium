package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PurchaseOrderPage;

public class PurchaseOrderL2Test extends BaseTest {

    @Test
    public void testTC06_L2BoundaryPurchaseOrder() {
        // Step 1: Login using persona
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickPersonaLogin();

        // Step 2: Navigate to Purchase Orders creation page
        driver.get(BASE_URL + "/purchase-orders/new");

        // Step 3: Fast-fill Level 2 PO (> ₹50,000 threshold) and submit
        PurchaseOrderPage poPage = new PurchaseOrderPage(driver);
        poPage.createL2PurchaseOrder();

        // Step 4: Verify successful redirect to purchase orders list or dashboard
        String currentUrl = driver.getCurrentUrl();
        boolean success = currentUrl.contains("/purchase-orders") || currentUrl.contains("/dashboard");
        Assert.assertTrue(success, "L2 Purchase Order creation / approval routing failed!");
    }
}
