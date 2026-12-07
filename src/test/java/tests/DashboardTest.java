package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.DashboardPage;

public class DashboardTest extends BaseTest {

    @Test
    public void testTC02_DashboardMetricsAndHeaderValidation() {
        // Step 1: Login using Procurement persona
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickPersonaLogin();

        // Step 2: Verify Dashboard elements
        DashboardPage dashboardPage = new DashboardPage(driver);
        boolean isLoaded = dashboardPage.isDashboardLoaded();

        Assert.assertTrue(isLoaded, "Dashboard header/metrics failed to load!");
    }
}
