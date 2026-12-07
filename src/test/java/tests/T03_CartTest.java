package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import io.qameta.allure.*;
import pages.P03_CartPage;
import pages.P02_InventoryPage;
import pages.P01_LoginPage;

@Epic("SauceDemo E-Shop")
@Feature("Nákupný košík")
public class T03_CartTest extends BaseTest {

    private P01_LoginPage loginPage;
    private P02_InventoryPage inventoryPage;
    private P03_CartPage cartPage;

    @BeforeMethod
    public void pripravKosikPredTestom() {
        loginPage = new P01_LoginPage(driver);
        inventoryPage = new P02_InventoryPage(driver);
        cartPage = new P03_CartPage(driver);

        loginPage.prihlasSa("standard_user", "secret_sauce");
        inventoryPage.pridajProduktDoKosikaPodlaNazvu("Sauce Labs Backpack");
        inventoryPage.otvorKosik();
    }

    @Test(priority = 1, description = "Overenie zobrazenia pridaného produktu v košíku")
    @Story("Kontrola obsahu košíka")
    @Severity(SeverityLevel.CRITICAL)
    public void testObsahKosika() {
        Assert.assertEquals(cartPage.ziskajNadpis(), "Your Cart");
        Assert.assertEquals(cartPage.ziskajPocetPoloziekVKosiku(), 1);
        Assert.assertTrue(cartPage.jeProduktVKosiku("Sauce Labs Backpack"), "Produkt sa nenachádza v košíku");
    }

    @Test(priority = 2, description = "Odobranie produktu priamo v košíku")
    @Story("Úprava položiek v košíku")
    @Severity(SeverityLevel.NORMAL)
    public void testOdobranieProduktuVKosiku() {
        cartPage.odoberProduktZKosika("Sauce Labs Backpack");
        Assert.assertEquals(cartPage.ziskajPocetPoloziekVKosiku(), 0, "Košík by mal byť prázdny");
    }

    @Test(priority = 3, description = "Návrat z košíka späť na zoznam produktov")
    @Story("Navigácia z košíka")
    @Severity(SeverityLevel.MINOR)
    public void testNavratZKosikaNaProdukty() {
        cartPage.klikniPokracovatVNakupe();
        Assert.assertEquals(inventoryPage.ziskajNadpis(), "Products");
    }
}