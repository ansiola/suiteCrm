package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AccountDetailPage extends LoadablePage {

    public AccountDetailPage(WebDriver driver) {
        super(driver);
    }

    @Override
    protected void isLoaded() throws Error {
        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.urlContains("DetailView"),
                    ExpectedConditions.urlContains("module=Accounts&action=DetailView")
            ));
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h2[@class='module-title-text']")
            ));
        } catch (Exception e) {
            throw new Error("Account detail page did not load correctly. URL: " + driver.getCurrentUrl(), e);
        }
    }

    @Override
    protected void load() {
        // Loaded after save
    }

    public String getAccountName() {
        try {
            String name = driver.findElement(By.xpath("//h2[@class='module-title-text']")).getText().trim();
            System.out.println("Account name from page: " + name);
            return name;
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isAccountNameEqualTo(String expectedName) {
        String actualName = getAccountName();
        boolean matches = actualName.equalsIgnoreCase(expectedName);
        System.out.println("Expected: '" + expectedName + "', Actual: '" + actualName + "', Match: " + matches);
        return matches;
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}