package pages;

import models.Account;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wrappers.Input;
import wrappers.Button;

public class AddAccountPage extends LoadablePage {
    private Input nameInput;
    private Input phoneInput;
    private Input websiteInput;
    private Button saveButton;

    public AddAccountPage(WebDriver driver) {
        super(driver);
        this.nameInput = new Input(driver, "Name");
        this.phoneInput = new Input(driver, "Phone");
        this.websiteInput = new Input(driver, "Website");
        this.saveButton = new Button(driver);
    }

    @Override
    protected void isLoaded() throws Error {
        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.visibilityOfElementLocated(By.name("name")),
                    ExpectedConditions.urlContains("EditView")
            ));
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[@value='Save'] | //input[@title='Save']")
            ));
        } catch (Exception e) {
            throw new Error("Add Account page did not load correctly", e);
        }
    }

    @Override
    protected void load() {
        driver.get("https://demo.suiteondemand.com/index.php?module=Accounts&action=EditView");
        isLoaded();
    }

    // Chain of Invocations
    public AddAccountPage fillName(String name) {
        if (name != null) {
            nameInput.write(name);
            sleep(500);
        }
        return this;
    }

    public AddAccountPage fillPhone(String phone) {
        if (phone != null) {
            phoneInput.write(phone);
            sleep(500);
        }
        return this;
    }

    public AddAccountPage fillWebsite(String website) {
        if (website != null) {
            websiteInput.write(website);
            sleep(500);
        }
        return this;
    }

    // Full chain to create account
    public AccountDetailPage createAccount(Account account) {
        return fillName(account.getName())
                .fillPhone(account.getPhone())
                .fillWebsite(account.getWebsite())
                .save();
    }

    public AccountDetailPage save() {
        saveButton.clickByValue("Save");
        sleep(3000);
        AccountDetailPage detailPage = new AccountDetailPage(driver);
        detailPage.isLoaded();
        return detailPage;
    }
}