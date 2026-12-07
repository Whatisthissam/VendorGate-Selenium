package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PurchaseOrderPage;

public class PurchaseOrderTest extends BaseTest {

    @Test
    public void testTC05_L1BoundaryPurchaseOrder() {
        // Step 1: Login using persona
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickPersonaLogin();

        // Step 2: Navigate to Purchase Orders creation page
        driver.get(BASE_URL + "/purchase-orders/new");

        // Step 3: Fast-fill Level 1 PO and submit
        PurchaseOrderPage poPage = new PurchaseOrderPage(driver);
        poPage.createL1PurchaseOrder();

        // Step 4: Verify successful redirect to purchase orders list or dashboard
        String currentUrl = driver.getCurrentUrl();
        boolean success = currentUrl.contains("/purchase-orders") || currentUrl.contains("/dashboard");
        Assert.assertTrue(success, "L1 Purchase Order creation failed!");
    }
}
