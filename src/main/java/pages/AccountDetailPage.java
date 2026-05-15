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
            // После сохранения аккаунта SuiteCRM показывает DetailView
            wait.until(ExpectedConditions.urlContains("DetailView"));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".detail-view, #DetailView")));
            // Проверяем наличие заголовка с информацией об аккаунте
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='account-name'] | //h2[contains(text(), 'Account')]")));
        } catch (Exception e) {
            throw new Error("Account detail page did not load correctly", e);
        }
    }

    @Override
    protected void load() {
        // Страница загружается после сохранения
    }

    public String getAccountName() {
        try {
            return driver.findElement(By.xpath("//span[@class='account-name'] | //div[@class='module-title']//h2")).getText();
        } catch (Exception e) {
            return "Not found";
        }
    }
}