package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class VendorNegativePage {
    WebDriver driver;

    // Robust submit button locator matching any variation
    By submitBtn = By.xpath("//button[contains(., 'Submit Registration') or contains(., 'Submit') or contains(., 'Register')]");

    // Locator for error messages or alert banners
    By errorMessage = By.xpath("//*[contains(text(), 'required') or contains(text(), 'error') or contains(text(), 'Invalid') or contains(@class, 'text-red')]");

    public VendorNegativePage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickSubmitWithoutFilling() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(submitBtn));
        submitButton.click();
    }

    public boolean isErrorDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement err = wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage));
            return err.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
