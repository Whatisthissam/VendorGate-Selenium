package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class PurchaseOrderPage {
    WebDriver driver;

    By level1PresetBtn = By.xpath("//button[contains(., 'Level 1') or contains(., 'Random Valid PO') or contains(., 'Auto-Fill')]");
    By level2PresetBtn = By.xpath("//button[contains(., 'Level 2')]");

    // Flexible locator matching any Submit Requisition button regardless of trailing approval text
    By submitRequisitionBtn = By.xpath("//button[contains(., 'Submit Requisition')]");

    public PurchaseOrderPage(WebDriver driver) {
        this.driver = driver;
    }

    private void clickSubmitButton(WebDriverWait wait) {
        WebElement submitBtn = wait.until(ExpectedConditions.presenceOfElementLocated(submitRequisitionBtn));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", submitBtn);

        try {
            wait.until(ExpectedConditions.elementToBeClickable(submitBtn)).click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submitBtn);
        }
    }

    public void createL1PurchaseOrder() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement presetBtn = wait.until(ExpectedConditions.elementToBeClickable(level1PresetBtn));
        presetBtn.click();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        clickSubmitButton(wait);
    }

    public void createL2PurchaseOrder() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement presetBtn = wait.until(ExpectedConditions.elementToBeClickable(level2PresetBtn));
        presetBtn.click();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        clickSubmitButton(wait);
    }
}
