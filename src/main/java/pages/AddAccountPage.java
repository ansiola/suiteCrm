package pages;

import models.Account;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wrappers.Input;

public class AddAccountPage extends LoadablePage {

    private Input nameInput;
    private Input phoneInput;
    private Input websiteInput;

    public AddAccountPage(WebDriver driver) {
        super(driver);
        nameInput = new Input(driver, "Name");
        phoneInput = new Input(driver, "Phone");
        websiteInput = new Input(driver, "Website");
    }

    @Override
    protected void isLoaded() throws Error {
        try {
            // Проверяем, что мы на странице редактирования аккаунта
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.visibilityOfElementLocated(By.name("name")),
                    ExpectedConditions.urlContains("EditView")
            ));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@value='Save'] | //input[@title='Save']")));
        } catch (Exception e) {
            throw new Error("Add Account page did not load correctly", e);
        }
    }

    @Override
    protected void load() {
        driver.get("https://demo.suiteondemand.com/index.php?module=Accounts&action=EditView&return_module=Accounts&return_action=DetailView");
        isLoaded();
    }

    // Chain Of Invocations - возвращаем this для chaining
    public AddAccountPage fillName(String name) throws InterruptedException {
        if (name != null) {
            nameInput.write(name);
            Thread.sleep(500); // Небольшая задержка для стабильности
        }
        return this;
    }

    public AddAccountPage fillPhone(String phone) throws InterruptedException {
        if (phone != null) {
            phoneInput.write(phone);
            Thread.sleep(500);
        }
        return this;
    }

    public AddAccountPage fillWebsite(String website) throws InterruptedException {
        if (website != null) {
            websiteInput.write(website);
            Thread.sleep(500);
        }
        return this;
    }

    // Полная цепочка для создания аккаунта - возвращает AccountDetailPage
    public AccountDetailPage createAccount(Account account) throws InterruptedException {
        return fillName(account.getName())
                .fillPhone(account.getPhone())
                .fillWebsite(account.getWebsite())
                .saveAccount();
    }

    public AccountDetailPage saveAccount() throws InterruptedException {
        Thread.sleep(1000); // Ждем стабильности формы

        // Пробуем разные варианты кнопки Save
        By saveButton = By.xpath("//input[@value='Save'] | //input[@title='Save'] | //input[@name='Save']");
        wait.until(ExpectedConditions.elementToBeClickable(saveButton));
        driver.findElement(saveButton).click();

        System.out.println("Save button clicked, waiting for detail page...");
        Thread.sleep(3000); // Ждем редиректа

        AccountDetailPage detailPage = new AccountDetailPage(driver);
        detailPage.isLoaded();
        return detailPage;
    }
}