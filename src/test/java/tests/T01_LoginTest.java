package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import io.qameta.allure.*;
import pages.P01_LoginPage;

@Epic("SauceDemo E-Shop")
@Feature("Prihlasovanie")
public class T01_LoginTest extends BaseTest {

    private P01_LoginPage loginPage;

    @BeforeMethod
    public void inicializujStranky() {
        loginPage = new P01_LoginPage(driver);
    }

    // --- POZITÍVNE TESTY ---

    @Test(priority = 1, description = "Úspešné prihlásenie so štandardným používateľom")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Platné prihlásenie")
    public void testUspesnePrihlasenieStandardnyPouzivatel() {
        loginPage.prihlasSa("standard_user", "secret_sauce");

        Assert.assertEquals(loginPage.ziskajNadpisInventory(), "Products", "Nadpis stránky nesedí");
    }

    @Test(priority = 2, description = "Úspešné prihlásenie s problem_user")
    @Story("Úspešné prihlásenie")
    @Severity(SeverityLevel.NORMAL)
    public void testUspesnePrihlasenieProblemovyPouzivatel() {
        loginPage.prihlasSa("problem_user", "secret_sauce");

        Assert.assertEquals(loginPage.ziskajNadpisInventory(), "Products");
    }

    // --- NEGATÍVNE TESTY (CHYBOVÉ HLÁŠKY) ---

    @Test(priority = 3, description = "Prihlásenie zablokovaného používateľa")
    @Story("Neúspešné prihlásenie a chybové hlášky")
    @Severity(SeverityLevel.CRITICAL)
    public void testPrihlasenieZablokovanyPouzivatel() {
        loginPage.prihlasSa("locked_out_user", "secret_sauce");

        Assert.assertTrue(loginPage.jeChybaZobrazena(), "Chybová hláška sa nezobrazila");
        Assert.assertEquals(
            loginPage.ziskajChybovuHlasku(),
            "Epic sadface: Sorry, this user has been locked out."
        );
    }

    @Test(priority = 4, description = "Prihlásenie s nesprávnym heslom")
    @Story("Neúspešné prihlásenie a chybové hlášky")
    @Severity(SeverityLevel.CRITICAL)
    public void testPrihlasenieNespravneHeslo() {
        loginPage.prihlasSa("standard_user", "nespravne_heslo");

        Assert.assertEquals(
            loginPage.ziskajChybovuHlasku(),
            "Epic sadface: Username and password do not match any user in this service"
        );
    }

    @Test(priority = 5, description = "Prihlásenie s prázdnym používateľským menom")
    @Story("Neúspešné prihlásenie a chybové hlášky")
    @Severity(SeverityLevel.NORMAL)
    public void testPrihlaseniePrazdneMeno() {
        loginPage.prihlasSa("", "secret_sauce");

        Assert.assertEquals(
            loginPage.ziskajChybovuHlasku(),
            "Epic sadface: Username is required"
        );
    }

    @Test(priority = 6, description = "Prihlásenie s prázdnym heslom")
    @Story("Neúspešné prihlásenie a chybové hlášky")
    @Severity(SeverityLevel.NORMAL)
    public void testPrihlaseniePrazdneHeslo() {
        loginPage.prihlasSa("standard_user", "");

        Assert.assertEquals(
            loginPage.ziskajChybovuHlasku(),
            "Epic sadface: Password is required"
        );
    }

    @Test(priority = 7, description = "Prihlásenie s oboma prázdnymi poľami")
    @Story("Neúspešné prihlásenie a chybové hlášky")
    @Severity(SeverityLevel.MINOR)
    public void testPrihlaseniePrazdneUdaje() {
        loginPage.prihlasSa("", "");

        Assert.assertEquals(
            loginPage.ziskajChybovuHlasku(),
            "Epic sadface: Username is required"
        );
    }
}