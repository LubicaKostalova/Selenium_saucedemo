package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import io.qameta.allure.*;
import pages.P03_CartPage;
import pages.P04_CheckoutPage;
import pages.P02_InventoryPage;
import pages.P01_LoginPage;

@Epic("SauceDemo E-Shop")
@Feature("Pokladňa a dokončenie objednávky")
public class T04_CheckoutTest extends BaseTest {

    private P01_LoginPage loginPage;
    private P02_InventoryPage inventoryPage;
    private P03_CartPage cartPage;
    private P04_CheckoutPage checkoutPage;

    @BeforeMethod
    public void pripravPokladnuPredTestom() {
        loginPage = new P01_LoginPage(driver);
        inventoryPage = new P02_InventoryPage(driver);
        cartPage = new P03_CartPage(driver);
        checkoutPage = new P04_CheckoutPage(driver);

        loginPage.prihlasSa("standard_user", "secret_sauce");
        inventoryPage.pridajProduktDoKosikaPodlaNazvu("Sauce Labs Backpack");
        inventoryPage.otvorKosik();
        cartPage.klikniCheckout();
    }

    @Test(priority = 1, description = "Chybová hláška pri nevyplnenom mene v pokladni")
    @Story("Validácia údajov zákazníka")
    @Severity(SeverityLevel.NORMAL)
    public void testChybovaHlaskaPrazdneMeno() {
        checkoutPage.vyplnUdajeZakaznika("", "Novák", "97101");
        checkoutPage.klikniPokracovat();

        Assert.assertEquals(checkoutPage.ziskajChybovuHlasku(), "Error: First Name is required");
    }

    @Test(priority = 2, description = "Chybová hláška pri nevyplnenom priezvisku v pokladni")
    @Story("Validácia údajov zákazníka")
    @Severity(SeverityLevel.NORMAL)
    public void testChybovaHlaskaPrazdnePriezvisko() {
        checkoutPage.vyplnUdajeZakaznika("Ján", "", "97101");
        checkoutPage.klikniPokracovat();

        Assert.assertEquals(checkoutPage.ziskajChybovuHlasku(), "Error: Last Name is required");
    }

    @Test(priority = 3, description = "Chybová hláška pri nevyplnenom PSČ v pokladni")
    @Story("Validácia údajov zákazníka")
    @Severity(SeverityLevel.NORMAL)
    public void testChybovaHlaskaPrazdnePsc() {
        checkoutPage.vyplnUdajeZakaznika("Ján", "Novák", "");
        checkoutPage.klikniPokracovat();

        Assert.assertEquals(checkoutPage.ziskajChybovuHlasku(), "Error: Postal Code is required");
    }

    @Test(priority = 4, description = "Kompletné úspešné dokončenie objednávky (End-to-End)")
    @Story("Úspešné odoslanie objednávky")
    @Severity(SeverityLevel.BLOCKER)
    public void testUspesneDokoncenieObjednavky() {
        checkoutPage.vyplnUdajeZakaznika("Ján", "Novák", "97101");
        checkoutPage.klikniPokracovat();

        Assert.assertTrue(checkoutPage.ziskajCenuBezDane().contains("29.99"), "Nesedí cena bez dane");
        Assert.assertTrue(checkoutPage.ziskajCelkovuCenu().contains("32.39"), "Nesedí celková cena s daňou");

        checkoutPage.klikniDokoncitObjednavku();

        Assert.assertEquals(checkoutPage.ziskajTextPotvrdenia(), "Thank you for your order!");
        checkoutPage.klikniSpatNaProdukty();
        Assert.assertEquals(inventoryPage.ziskajNadpis(), "Products");
    }
}