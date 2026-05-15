package tests;

import models.Contact;
import pages.ContactDetailPage;
import pages.MainPage;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class ContactTest extends BaseTest {

    @Test(description = "Test creating a simple contact with Chain of Invocations")
    public void testCreateSimpleContact() throws InterruptedException {
        SoftAssert softAssert = new SoftAssert();

        // 1. Login
        MainPage mainPage = loginPage.login(USERNAME, PASSWORD);
        softAssert.assertNotNull(mainPage, "Main page should load");

        // 2. Create test data
        String uniqueFirstName = "John" + System.currentTimeMillis();
        String uniqueLastName = "Doe";
        String fullNameExpected = uniqueFirstName + " " + uniqueLastName;

        Contact contact = new Contact.Builder()
                .withFirstName(uniqueFirstName)
                .withLastName(uniqueLastName)
                .withPhone("+1234567890")
                .withEmail("john@test.com")
                .withTitle("Manager")
                .withDepartment("Sales")
                .build();

        System.out.println("=== Creating contact ===");
        System.out.println("Expected contact name: " + fullNameExpected);

        // 3. Create contact using Chain of Invocations
        ContactDetailPage detailPage = mainPage
                .goToCreateContact()
                .createContact(contact);

        // 4. Verify we are on the correct page (DetailView)
        String currentUrl = detailPage.getCurrentUrl();
        System.out.println("Current URL: " + currentUrl);
        softAssert.assertTrue(currentUrl.contains("DetailView"),
                "Should be on DetailView page. Current URL: " + currentUrl);

        // 5. Get actual contact name from the page (will be in UPPERCASE)
        String actualContactName = detailPage.getFullName();
        System.out.println("Actual contact name (from page): '" + actualContactName + "'");

        // 6. Verify contact name matches IGNORING CASE (because SuiteCRM converts to uppercase)
        softAssert.assertTrue(detailPage.isContactNameCorrectIgnoreCase(uniqueFirstName, uniqueLastName),
                "Contact name should match ignoring case. Expected: '" + fullNameExpected +
                        "', Actual: '" + actualContactName + "'");

        // 7. Alternative verification - check if contains both names (ignoring case)
        softAssert.assertTrue(detailPage.containsNameIgnoreCase(uniqueFirstName, uniqueLastName),
                "Contact name should contain both first and last name (ignoring case)");

        // 8. Optional: Check URL contains record ID (indicates successful creation)
        softAssert.assertTrue(currentUrl.contains("record="),
                "URL should contain record ID, indicating contact was created");

        System.out.println("=== Contact created successfully: " + fullNameExpected + " ===");
        System.out.println("Note: SuiteCRM displays names in UPPERCASE on detail page");
        softAssert.assertAll();
    }
}