package tests;

import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    protected WebDriver driver;
    protected final String ZAKLADNA_URL = "https://saucedemo.com";

    @BeforeMethod
    public void pripravPrehliadac() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get(ZAKLADNA_URL);
    }

    @AfterMethod(alwaysRun = true)
    public void ukonciPrehliadac(ITestResult vysledokTestu) {
        if (vysledokTestu.getStatus() == ITestResult.FAILURE && driver != null) {
            ulozScreenshot(driver);
        }
        if (driver != null) {
            driver.quit();
        }
    }

    @Attachment(value = "Screenshot pri zlyhani", type = "image/png")
    public byte[] ulozScreenshot(WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }
}