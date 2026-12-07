package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected WebElement cakajNaZobrazenie(By lokator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(lokator));
    }

    protected void klikni(By lokator) {
        cakajNaZobrazenie(lokator).click();
    }

    protected void napisText(By lokator, String text) {
        WebElement element = cakajNaZobrazenie(lokator);
        element.clear();
        element.sendKeys(text);
    }

    protected String ziskajText(By lokator) {
        return cakajNaZobrazenie(lokator).getText();
    }

    protected boolean jeZobrazene(By lokator) {
        try {
            return cakajNaZobrazenie(lokator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}