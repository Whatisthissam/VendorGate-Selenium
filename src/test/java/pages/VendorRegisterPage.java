package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class VendorRegisterPage {
    WebDriver driver;

    // Exact locator for the Auto-Fill button you showed in the screenshot
    By autoFillBtn = By.xpath("//button[contains(., 'Auto-Fill Valid Vendor')]");

    // Robust locator for Submit Registration
    By submitBtn = By.xpath("//button[contains(., 'Submit Registration') or contains(., 'Submit') or contains(., 'Register')]");

    public VendorRegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    public void autofillAndSubmit() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Step 1: Click the "Auto-Fill Valid Vendor" button
        WebElement seedButton = wait.until(ExpectedConditions.elementToBeClickable(autoFillBtn));
        seedButton.click();

        // Brief pause to let form state settle and inputs populate completely
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Step 2: Click the submit button safely
        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(submitBtn));
        submitButton.click();
    }
}
