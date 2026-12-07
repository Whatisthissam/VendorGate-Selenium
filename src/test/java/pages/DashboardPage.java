package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class DashboardPage {
    WebDriver driver;

    By dashboardElement = By.xpath("//*[contains(text(), 'Dashboard') or contains(text(), 'Overview') or contains(text(), 'Welcome')]");
    By vendorsMenuLink = By.xpath("//a[contains(@href, '/vendors') or contains(text(), 'Vendor')]");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isDashboardLoaded() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardElement));
        return element.isDisplayed();
    }

    public void clickVendorsMenu() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(vendorsMenuLink));
        link.click();
    }
}
