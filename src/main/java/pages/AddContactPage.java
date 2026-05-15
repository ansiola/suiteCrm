package pages;

import models.Contact;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wrappers.Input;

public class AddContactPage extends LoadablePage {

    private Input firstNameInput;
    private Input lastNameInput;
    private Input phoneInput;
    private Input emailInput;
    private Input titleInput;
    private Input departmentInput;

    public AddContactPage(WebDriver driver) {
        super(driver);
        firstNameInput = new Input(driver, "First Name");
        lastNameInput = new Input(driver, "Last Name");
        phoneInput = new Input(driver, "Phone");
        emailInput = new Input(driver, "Email");
        titleInput = new Input(driver, "Title");
        departmentInput = new Input(driver, "Department");
    }

    @Override
    protected void isLoaded() throws Error {
        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.visibilityOfElementLocated(By.name("first_name")),
                    ExpectedConditions.urlContains("EditView")
            ));
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[@value='Save'] | //input[@title='Save'] | //input[@name='Save']")
            ));
        } catch (Exception e) {
            throw new Error("Add Contact page did not load correctly", e);
        }
    }

    @Override
    protected void load() {
        driver.get("https://demo.suiteondemand.com/index.php?module=Contacts&action=EditView");
        isLoaded();
    }

    // Chain Of Invocations
    public AddContactPage fillFirstName(String firstName) throws InterruptedException {
        if (firstName != null) {
            firstNameInput.write(firstName);
            Thread.sleep(500);
        }
        return this;
    }

    public AddContactPage fillLastName(String lastName) throws InterruptedException {
        if (lastName != null) {
            lastNameInput.write(lastName);
            Thread.sleep(500);
        }
        return this;
    }

    public AddContactPage fillPhone(String phone) throws InterruptedException {
        if (phone != null) {
            phoneInput.write(phone);
            Thread.sleep(500);
        }
        return this;
    }

    public AddContactPage fillEmail(String email) throws InterruptedException {
        if (email != null) {
            try {
                emailInput.write(email);
                Thread.sleep(500);
            } catch (Exception e) {
                System.out.println("Email field not found, continuing...");
            }
        }
        return this;
    }

    public AddContactPage fillTitle(String title) throws InterruptedException {
        if (title != null) {
            try {
                titleInput.write(title);
                Thread.sleep(500);
            } catch (Exception e) {
                System.out.println("Title field not found, continuing...");
            }
        }
        return this;
    }

    public AddContactPage fillDepartment(String department) throws InterruptedException {
        if (department != null) {
            try {
                departmentInput.write(department);
                Thread.sleep(500);
            } catch (Exception e) {
                System.out.println("Department field not found, continuing...");
            }
        }
        return this;
    }

    // Создание контакта - возвращаем ContactDetailPage
    public ContactDetailPage createContact(Contact contact) throws InterruptedException {
        return fillFirstName(contact.getFirstName())
                .fillLastName(contact.getLastName())
                .fillPhone(contact.getPhone())
                .fillEmail(contact.getEmail())
                .fillTitle(contact.getTitle())
                .fillDepartment(contact.getDepartment())
                .saveContact();
    }

    public ContactDetailPage saveContact() throws InterruptedException {
        Thread.sleep(1000);

        By saveButton = By.xpath("//input[@value='Save'] | //input[@title='Save'] | //input[@name='Save']");
        wait.until(ExpectedConditions.elementToBeClickable(saveButton));
        driver.findElement(saveButton).click();

        System.out.println("Save button clicked, waiting for detail page...");
        Thread.sleep(3000);

        // Возвращаем страницу деталей контакта
        ContactDetailPage detailPage = new ContactDetailPage(driver);
        detailPage.isLoaded();
        return detailPage;
    }
}