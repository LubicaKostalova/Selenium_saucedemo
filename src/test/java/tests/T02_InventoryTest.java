package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.qameta.allure.*;
import pages.P02_InventoryPage;
import pages.P01_LoginPage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Epic("SauceDemo E-Shop")
@Feature("Katalóg produktov")
public class T02_InventoryTest extends BaseTest {

    private P01_LoginPage loginPage;
    private P02_InventoryPage inventoryPage;

    @BeforeMethod
    public void prihlasSaPredTestom() {
        loginPage = new P01_LoginPage(driver);
        inventoryPage = new P02_InventoryPage(driver);
        loginPage.prihlasSa("standard_user", "secret_sauce");
    }

    @Test(priority = 1, description = "Overenie zobrazenia všetkých 6 produktov")
    @Story("Zobrazenie katalógu")
    @Severity(SeverityLevel.CRITICAL)
    public void testZobrazenieProduktov() {
        Assert.assertEquals(inventoryPage.ziskajNadpis(), "Products");
        Assert.assertEquals(inventoryPage.ziskajPocetProduktov(), 6, "Počet produktov nie je 6");
    }

    @Test(priority = 2, description = "Pridanie jedného a viacerých produktov do košíka")
    @Story("Správa košíka z katalógu")
    @Severity(SeverityLevel.CRITICAL)
    public void testPridanieProduktovDoKosika() {
        Assert.assertFalse(inventoryPage.jeOdznakKosikaZobrazeny(), "Košík by mal byť na začiatku prázdny");

        inventoryPage.pridajProduktDoKosikaPodlaNazvu("Sauce Labs Backpack");
        Assert.assertEquals(inventoryPage.ziskajPocetVKosiku(), "1");

        inventoryPage.pridajProduktDoKosikaPodlaNazvu("Sauce Labs Bike Light");
        Assert.assertEquals(inventoryPage.ziskajPocetVKosiku(), "2");
    }

    @Test(priority = 3, description = "Odobranie produktu z košíka priamo zo zoznamu")
    @Story("Správa košíka z katalógu")
    @Severity(SeverityLevel.NORMAL)
    public void testOdobranieProduktuZKosika() {
        inventoryPage.pridajProduktDoKosikaPodlaNazvu("Sauce Labs Backpack");
        Assert.assertEquals(inventoryPage.ziskajPocetVKosiku(), "1");

        inventoryPage.odoberProduktZKosikaPodlaNazvu("Sauce Labs Backpack");
        Assert.assertFalse(inventoryPage.jeOdznakKosikaZobrazeny(), "Odznak košíka mal zmiznúť");
    }

    @Test(priority = 4, description = "Zoradenie produktov podľa názvu Z-A")
    @Story("Filtrovanie a radenie produktov")
    @Severity(SeverityLevel.NORMAL)
    public void testZoradeniePodlaNazvuZostupne() {
        inventoryPage.zoradProduktyPodlaHodnoty("za");

        List<String> aktualneNazvy = inventoryPage.ziskajVsetkyNazvyProduktov();
        List<String> ocakavaneNazvy = new ArrayList<>(aktualneNazvy);
        ocakavaneNazvy.sort(Collections.reverseOrder());

        Assert.assertEquals(aktualneNazvy, ocakavaneNazvy, "Produkty nie sú zoradené od Z po A");
    }

    @Test(priority = 5, description = "Zoradenie produktov podľa ceny od najlacnejšieho")
    @Story("Filtrovanie a radenie produktov")
    @Severity(SeverityLevel.NORMAL)
    public void testZoradeniePodlaCenyVzostupne() {
        inventoryPage.zoradProduktyPodlaHodnoty("lohi");

        List<Double> aktualneCeny = inventoryPage.ziskajVsetkyCenyProduktov();
        List<Double> ocakavaneCeny = new ArrayList<>(aktualneCeny);
        Collections.sort(ocakavaneCeny);

        Assert.assertEquals(aktualneCeny, ocakavaneCeny, "Produkty nie sú zoradené od najnižšej ceny");
    }

    @Test(priority = 6, description = "Otvorenie detailu konkrétneho produktu")
    @Story("Detail produktu")
    @Severity(SeverityLevel.MINOR)
    public void testOtvorenieDetailuProduktu() {
        inventoryPage.otvorDetailProduktu("Sauce Labs Bolt T-Shirt");
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory-item.html"), "Nepresmerovalo na detail produktu");
    }

    @Test(priority = 7, description = "Odhlásenie používateľa cez bočné menu")
    @Story("Odhlásenie používateľa")
    @Severity(SeverityLevel.CRITICAL)
    public void testOdhlaseniePouzivatela() {
        inventoryPage.odhlasSa();
        //Assert.assertEquals(driver.getCurrentUrl(), "https://saucedemo.com", "Používateľ nebol presmerovaný na prihlásenie");
        Assert.assertEquals(driver.getCurrentUrl(), ZAKLADNA_URL, "Používateľ nebol presmerovaný na prihlásenie");
    }
}