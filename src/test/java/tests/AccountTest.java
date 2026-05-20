package tests;

import models.Account;
import pages.AccountDetailPage;
import pages.MainPage;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AccountTest extends BaseTest {

    @Test(description = "Test creating account with Chain of Invocations")
    public void testCreateSimpleAccount() {
        SoftAssert softAssert = new SoftAssert();

        // Step 1: Login using Loadable Page
        MainPage mainPage = loginPage.loginAs(USERNAME, PASSWORD);
        softAssert.assertNotNull(mainPage, "Main page should load");

        // Step 2: Create test data using Value Object with Builder
        String uniqueName = "Test Account " + System.currentTimeMillis();
        Account account = new Account.Builder()
                .withName(uniqueName)
                .withPhone("+1234567890")
                .withWebsite("www.test.com")
                .build();

        System.out.println("=== Creating account: " + uniqueName + " ===");

        // Step 3: Chain of Invocations - one line!
        AccountDetailPage detailPage = mainPage
                .goToCreateAccount()
                .createAccount(account);

        // Step 4: Verify URL
        String currentUrl = detailPage.getCurrentUrl();
        System.out.println("Current URL: " + currentUrl);
        softAssert.assertTrue(currentUrl.contains("DetailView"),
                "Should be on DetailView page");

        // Step 5: Verify account name (ignoring case because SuiteCRM converts to uppercase)
        boolean nameMatches = detailPage.isAccountNameEqualTo(uniqueName);
        softAssert.assertTrue(nameMatches,
                "Account name should match. Expected: '" + uniqueName + "'");

        System.out.println("=== Account created successfully: " + uniqueName + " ===");
        softAssert.assertAll();
    }

    @Test(description = "Test creating account with minimal fields")
    public void testCreateAccountMinimalFields() {
        SoftAssert softAssert = new SoftAssert();

        MainPage mainPage = loginPage.loginAs(USERNAME, PASSWORD);

        String uniqueName = "Minimal Account " + System.currentTimeMillis();
        Account account = new Account.Builder()
                .withName(uniqueName)
                .build();

        System.out.println("=== Creating minimal account: " + uniqueName + " ===");

        AccountDetailPage detailPage = mainPage
                .goToCreateAccount()
                .createAccount(account);

        softAssert.assertTrue(detailPage.getCurrentUrl().contains("DetailView"),
                "Should be on detail page");
        softAssert.assertTrue(detailPage.isAccountNameEqualTo(uniqueName),
                "Account name should match");

        softAssert.assertAll();
    }
}