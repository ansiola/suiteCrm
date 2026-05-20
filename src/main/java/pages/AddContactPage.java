package pages;

import models.Contact;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wrappers.Input;
import wrappers.Button;

public class AddContactPage extends LoadablePage {
    private Input firstNameInput;
    private Input lastNameInput;
    private Input phoneInput;
    private Input emailInput;
    private Button saveButton;

    public AddContactPage(WebDriver driver) {
        super(driver);
        this.firstNameInput = new Input(driver, "First Name");
        this.lastNameInput = new Input(driver, "Last Name");
        this.phoneInput = new Input(driver, "Phone");
        this.emailInput = new Input(driver, "Email");
        this.saveButton = new Button(driver);
    }

    @Override
    protected void isLoaded() throws Error {
        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.visibilityOfElementLocated(By.name("first_name")),
                    ExpectedConditions.urlContains("EditView")
            ));
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[@value='Save'] | //input[@title='Save']")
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

    // Chain of Invocations
    public AddContactPage fillFirstName(String firstName) {
        if (firstName != null) {
            firstNameInput.write(firstName);
            sleep(500);
        }
        return this;
    }

    public AddContactPage fillLastName(String lastName) {
        if (lastName != null) {
            lastNameInput.write(lastName);
            sleep(500);
        }
        return this;
    }

    public AddContactPage fillPhone(String phone) {
        if (phone != null) {
            phoneInput.write(phone);
            sleep(500);
        }
        return this;
    }

    public AddContactPage fillEmail(String email) {
        if (email != null) {
            try {
                emailInput.write(email);
                sleep(500);
            } catch (Exception e) {
                System.out.println("Email field not found, continuing...");
            }
        }
        return this;
    }

    // Full chain to create contact
    public ContactDetailPage createContact(Contact contact) {
        return fillFirstName(contact.getFirstName())
                .fillLastName(contact.getLastName())
                .fillPhone(contact.getPhone())
                .fillEmail(contact.getEmail())
                .save();
    }

    public ContactDetailPage save() {
        saveButton.clickByValue("Save");
        sleep(3000);
        ContactDetailPage detailPage = new ContactDetailPage(driver);
        detailPage.isLoaded();
        return detailPage;
    }
}