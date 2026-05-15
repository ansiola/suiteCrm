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
                    By.xpath("//h2[@class='module-title-text'] | //div[@class='module-title']//h2")
            ));
        } catch (Exception e) {
            throw new Error("Contact detail page did not load correctly. Current URL: " + driver.getCurrentUrl(), e);
        }
    }

    @Override
    protected void load() {
        // Страница загружается после сохранения
    }

    /**
     * Получает полное имя контакта из заголовка страницы в оригинальном регистре
     * @return полное имя контакта (например: "JOHN DOE")
     */
    public String getFullName() {
        try {
            By contactNameLocator = By.xpath("//h2[@class='module-title-text']");
            wait.until(ExpectedConditions.visibilityOfElementLocated(contactNameLocator));
            String fullText = driver.findElement(contactNameLocator).getText().trim();
            System.out.println("Contact title text (original): " + fullText);
            return fullText;
        } catch (Exception e) {
            System.out.println("Could not get contact name: " + e.getMessage());
            return "";
        }
    }

    /**
     * Проверяет, соответствует ли имя контакта ожидаемому (игнорируя регистр)
     * @param firstName имя
     * @param lastName фамилия
     * @return true если соответствует (без учета регистра)
     */
    public boolean isContactNameCorrectIgnoreCase(String firstName, String lastName) {
        String expectedName = firstName + " " + lastName;
        String actualName = getFullName();

        // Сравниваем без учета регистра
        boolean isCorrect = actualName.equalsIgnoreCase(expectedName);
        System.out.println("Expected: '" + expectedName + "', Actual: '" + actualName + "', Match (ignore case): " + isCorrect);
        return isCorrect;
    }

    /**
     * Проверяет, содержит ли имя контакта ожидаемые значения (без учета регистра)
     * @param firstName имя
     * @param lastName фамилия
     * @return true если содержит
     */
    public boolean containsNameIgnoreCase(String firstName, String lastName) {
        String actualName = getFullName().toUpperCase();
        String expectedFirstName = firstName.toUpperCase();
        String expectedLastName = lastName.toUpperCase();

        boolean containsFirst = actualName.contains(expectedFirstName);
        boolean containsLast = actualName.contains(expectedLastName);

        System.out.println("Contains first name '" + firstName + "': " + containsFirst);
        System.out.println("Contains last name '" + lastName + "': " + containsLast);

        return containsFirst && containsLast;
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}