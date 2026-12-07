package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {
    WebDriver driver;

    // Flexible locator: targets the first login persona card/button on the live page
    By personaButton = By.xpath("(//button | //div[contains(@class, 'cursor-pointer') or contains(@class, 'card')]) [1]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickPersonaLogin() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(personaButton));
        btn.click();
    }
}
