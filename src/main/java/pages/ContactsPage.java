package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ContactsPage extends LoadablePage {

    public ContactsPage(WebDriver driver) {
        super(driver);
    }

    @Override
    protected void isLoaded() throws Error {
        try {
            wait.until(ExpectedConditions.urlContains("module=Contacts"));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("listview-table")));
        } catch (Exception e) {
            throw new Error("Contacts page did not load correctly", e);
        }
    }

    @Override
    protected void load() {
        driver.get("https://demo.suiteondemand.com/index.php?module=Contacts&action=index");
        isLoaded();
    }
}