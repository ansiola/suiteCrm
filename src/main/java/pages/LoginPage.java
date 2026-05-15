package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends LoadablePage {
    private static final String URL = "https://demo.suiteondemand.com/index.php?module=Users&action=Login";

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Override
    protected void load() {
        driver.get(URL);
    }

    @Override
    protected void isLoaded() throws Error {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user_name")));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[type='password']")));
        } catch (Exception e) {
            throw new Error("Login page did not load correctly", e);
        }
    }

    public MainPage login(String username, String password) throws InterruptedException {
        driver.findElement(By.id("user_name")).sendKeys(username);
        driver.findElement(By.cssSelector("input[type='password']")).sendKeys(password);
        driver.findElement(By.name("Login")).click();

        MainPage mainPage = new MainPage(driver);
        mainPage.isLoaded();
        return mainPage;
    }
}