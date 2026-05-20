package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public abstract class LoadablePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public LoadablePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    protected abstract void isLoaded() throws Error;

    protected abstract void load();

    public final LoadablePage get() {
        load();
        isLoaded();
        return this;
    }

    protected void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}