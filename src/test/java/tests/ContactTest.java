package tests;

import models.Contact;
import pages.ContactDetailPage;
import pages.MainPage;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class ContactTest extends BaseTest {

    @Test(description = "Test creating contact with Chain of Invocations")
    public void testCreateSimpleContact() {
        SoftAssert softAssert = new SoftAssert();

        // Step 1: Login using Loadable Page
        MainPage mainPage = loginPage.loginAs(USERNAME, PASSWORD);
        softAssert.assertNotNull(mainPage, "Main page should load");

        // Step 2: Create test data using Value Object with Builder
        String uniqueFirstName = "John" + System.currentTimeMillis();
        String uniqueLastName = "Doe";
        Contact contact = new Contact.Builder()
                .withFirstName(uniqueFirstName)
                .withLastName(uniqueLastName)
                .withPhone("+1234567890")
                .withEmail("john@test.com")
                .build();

        System.out.println("=== Creating contact: " + contact.getFullName() + " ===");

        // Step 3: Chain of Invocations - one line!
        ContactDetailPage detailPage = mainPage
                .goToCreateContact()
                .createContact(contact);

        // Step 4: Verify URL
        String currentUrl = detailPage.getCurrentUrl();
        System.out.println("Current URL: " + currentUrl);
        softAssert.assertTrue(currentUrl.contains("DetailView"),
                "Should be on DetailView page. Current URL: " + currentUrl);

        // Step 5: Verify contact name (SuiteCRM displays in UPPERCASE)
        boolean nameMatches = detailPage.isContactNameEqualTo(uniqueFirstName, uniqueLastName);
        softAssert.assertTrue(nameMatches,
                "Contact name should match. Expected: '" + uniqueFirstName + " " + uniqueLastName + "'");

        // Alternative check using contains (more flexible)
        boolean containsName = detailPage.isContactNameContains(uniqueFirstName, uniqueLastName);
        softAssert.assertTrue(containsName,
                "Contact name should contain first and last name");

        System.out.println("=== Contact created successfully: " + contact.getFullName() + " ===");
        softAssert.assertAll();
    }

    @Test(description = "Test creating contact with minimal fields")
    public void testCreateContactMinimalFields() {
        SoftAssert softAssert = new SoftAssert();

        MainPage mainPage = loginPage.loginAs(USERNAME, PASSWORD);

        String uniqueFirstName = "Jane" + System.currentTimeMillis();
        String uniqueLastName = "Smith";
        Contact contact = new Contact.Builder()
                .withFirstName(uniqueFirstName)
                .withLastName(uniqueLastName)
                .build();

        System.out.println("=== Creating minimal contact: " + contact.getFullName() + " ===");

        ContactDetailPage detailPage = mainPage
                .goToCreateContact()
                .createContact(contact);

        softAssert.assertTrue(detailPage.getCurrentUrl().contains("DetailView"),
                "Should be on detail page");
        softAssert.assertTrue(detailPage.isContactNameContains(uniqueFirstName, uniqueLastName),
                "Contact name should contain first and last name");

        softAssert.assertAll();
    }

    @Test(description = "Test creating contact with special characters in name")
    public void testCreateContactWithSpecialCharacters() {
        SoftAssert softAssert = new SoftAssert();

        MainPage mainPage = loginPage.loginAs(USERNAME, PASSWORD);

        String uniqueFirstName = "José" + System.currentTimeMillis();
        String uniqueLastName = "Martínez";
        Contact contact = new Contact.Builder()
                .withFirstName(uniqueFirstName)
                .withLastName(uniqueLastName)
                .withPhone("+1234567890")
                .withEmail("jose@test.com")
                .build();

        System.out.println("=== Creating contact with special chars: " + contact.getFullName() + " ===");

        ContactDetailPage detailPage = mainPage
                .goToCreateContact()
                .createContact(contact);

        softAssert.assertTrue(detailPage.isContactNameContains(uniqueFirstName, uniqueLastName),
                "Contact name should contain special characters");

        softAssert.assertAll();
    }
}