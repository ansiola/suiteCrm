package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.LoginPage;
import utils.DriverManager;

public abstract class BaseTest {
    protected LoginPage loginPage;
    protected WebDriver driver;
    protected static final String USERNAME = "will";
    protected static final String PASSWORD = "will";

    @BeforeMethod
    public void setUp() {
        DriverManager.createChromeDriver();
        driver = DriverManager.getDriver();
        loginPage = new LoginPage(driver);
        loginPage.get(); // Loadable Page pattern
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }
}