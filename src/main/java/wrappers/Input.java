package wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Input {
    private WebDriver driver;
    private String label;
    private WebDriverWait wait;

    public Input(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void write(String text) {
        By locator = By.xpath(String.format("//div[contains(text(), '%s')]/parent::div//input | " +
                        "//label[contains(text(), '%s')]/following-sibling::div//input | " +
                        "//*[contains(@class, 'edit-view-row')]//*[contains(text(), '%s')]/ancestor::tr//input",
                label, label, label));

        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        driver.findElement(locator).clear();
        driver.findElement(locator).sendKeys(text);
    }

    public void clear() {
        By locator = By.xpath(String.format("//div[contains(text(), '%s')]/parent::div//input | " +
                "//label[contains(text(), '%s')]/following-sibling::div//input", label, label));

        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        driver.findElement(locator).clear();
    }
}