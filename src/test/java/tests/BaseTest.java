package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.LoginPage;
import utils.DriverManager;

public class BaseTest {
    protected LoginPage loginPage;
    protected WebDriver driver;
    protected final String USERNAME = "will";
    protected final String PASSWORD = "will";
    protected final String URL = "https://demo.suiteondemand.com/index.php?module=Users&action=Login";

    @BeforeMethod
    public void setUp() {
        DriverManager.createChromeDriver();
        driver = DriverManager.getDriver();
        driver.get(URL);
        loginPage = new LoginPage(driver);
    }

    @AfterMethod
    public void tearDown() throws InterruptedException {
        Thread.sleep(2000);
        DriverManager.quitDriver();
    }
}