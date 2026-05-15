package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MainPage extends LoadablePage {

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Override
    protected void isLoaded() throws Error {
        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.urlContains("index.php?module=Home"),
                    ExpectedConditions.urlContains("module=Home")
            ));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("content")));
        } catch (Exception e) {
            throw new Error("Main page did not load correctly", e);
        }
    }

    @Override
    protected void load() {
        // Главная страница загружается после логина
    }

    public AddAccountPage goToCreateAccount() {
        driver.get("https://demo.suiteondemand.com/index.php?module=Accounts&action=EditView&return_module=Accounts&return_action=DetailView");
        AddAccountPage addAccountPage = new AddAccountPage(driver);
        addAccountPage.isLoaded();
        return addAccountPage;
    }

    public AddContactPage goToCreateContact() {
        driver.get("https://demo.suiteondemand.com/index.php?module=Contacts&action=EditView&return_module=Contacts&return_action=DetailView");
        AddContactPage addContactPage = new AddContactPage(driver);
        addContactPage.isLoaded();
        return addContactPage;
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}