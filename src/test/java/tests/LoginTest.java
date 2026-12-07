package tests;

import base.BaseTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import java.time.Duration;

public class LoginTest extends BaseTest {

    @Test
    public void testTC01_ValidLoginAndDashboardRedirection() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickPersonaLogin();

        // Wait for URL to update to dashboard
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        boolean redirected = wait.until(ExpectedConditions.urlContains("/dashboard"));

        Assert.assertTrue(redirected, "Login failed or did not redirect to dashboard!");
    }
}
