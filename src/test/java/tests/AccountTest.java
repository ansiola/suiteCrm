package tests;

import models.Account;
import pages.AccountDetailPage;
import pages.MainPage;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AccountTest extends BaseTest {

    @Test(description = "Test creating a simple account with Chain of Invocations")
    public void testCreateSimpleAccount() throws InterruptedException {
        SoftAssert softAssert = new SoftAssert();

        // Loadable Page pattern - страница загружается и проверяется
        MainPage mainPage = loginPage.login(USERNAME, PASSWORD);
        softAssert.assertNotNull(mainPage, "Main page should load");

        // Создаем тестовые данные
        String uniqueName = "Test Account " + System.currentTimeMillis();
        Account account = new Account.Builder()
                .withName(uniqueName)
                .withPhone("+1234567890")
                .withWebsite("www.test.com")
                .build();

        // Chain of Invocations - цепочка вызовов
        AccountDetailPage detailPage = mainPage
                .goToCreateAccount()
                .createAccount(account);

        // Проверяем, что аккаунт создан
        softAssert.assertTrue(detailPage.getAccountName().contains(uniqueName) ||
                        driver.getCurrentUrl().contains("DetailView"),
                "Account should be created");

        System.out.println("Account created successfully: " + uniqueName);
        softAssert.assertAll();
    }
}