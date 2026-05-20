package wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Input {
    private WebDriver driver;
    private WebDriverWait wait;
    private String label;

    public Input(WebDriver driver, String label) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.label = label;
    }

    public Input write(String text) {
        By locator = By.xpath(String.format(
                "//div[contains(text(), '%s')]/parent::div//input | " +
                        "//label[contains(text(), '%s')]/following-sibling::div//input | " +
                        "//input[@name='%s']",
                label, label, label.toLowerCase().replace(" ", "_")));

        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        driver.findElement(locator).clear();
        driver.findElement(locator).sendKeys(text);
        return this;
    }

    public Input clear() {
        By locator = By.xpath(String.format(
                "//div[contains(text(), '%s')]/parent::div//input", label));
        driver.findElement(locator).clear();
        return this;
    }
}