package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ContactDetailPage extends LoadablePage {

    public ContactDetailPage(WebDriver driver) {
        super(driver);
    }

    @Override
    protected void isLoaded() throws Error {
        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.urlContains("DetailView"),
                    ExpectedConditions.urlContains("module=Contacts&action=DetailView")
            ));
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h2[@class='module-title-text']")
            ));
        } catch (Exception e) {
            throw new Error("Contact detail page did not load correctly. URL: " + driver.getCurrentUrl(), e);
        }
    }

    @Override
    protected void load() {
        // Loaded after save
    }

    public String getFullName() {
        try {
            String name = driver.findElement(By.xpath("//h2[@class='module-title-text']")).getText().trim();
            System.out.println("Contact name from page: " + name);
            return name;
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isContactNameEqualTo(String expectedFirstName, String expectedLastName) {
        String expectedFullName = expectedFirstName + " " + expectedLastName;
        String actualFullName = getFullName();
        boolean matches = actualFullName.equalsIgnoreCase(expectedFullName);
        System.out.println("Expected: '" + expectedFullName + "', Actual: '" + actualFullName + "', Match: " + matches);
        return matches;
    }

    public boolean isContactNameContains(String expectedFirstName, String expectedLastName) {
        String actualFullName = getFullName().toUpperCase();
        boolean containsFirst = actualFullName.contains(expectedFirstName.toUpperCase());
        boolean containsLast = actualFullName.contains(expectedLastName.toUpperCase());
        return containsFirst && containsLast;
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}