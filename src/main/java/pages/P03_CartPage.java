package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;

public class P03_CartPage extends BasePage {

    // Lokátory (XPath)
    private final By nadpisStranky = By.xpath("//span[@class='title']");
    private final By polozkyVKosiku = By.xpath("//div[@class='cart_item']");
    private final By tlacidloPokracovatVNakupe = By.xpath("//button[@id='continue-shopping']");
    private final By tlacidloCheckout = By.xpath("//button[@id='checkout']");

    public P03_CartPage(WebDriver driver) {
        super(driver);
    }

    @Step("Získanie nadpisu stránky košíka")
    public String ziskajNadpis() {
        return ziskajText(nadpisStranky);
    }

    @Step("Zistenie počtu položiek v košíku")
    public int ziskajPocetPoloziekVKosiku() {
        return driver.findElements(polozkyVKosiku).size();
    }

    @Step("Overenie prítomnosti produktu '{nazovProduktu}' v košíku")
    public boolean jeProduktVKosiku(String nazovProduktu) {
        By produkt = By.xpath("//div[@class='inventory_item_name' and text()='" + nazovProduktu + "']");
        return jeZobrazene(produkt);
    }

    @Step("Odobranie produktu '{nazovProduktu}' z košíka")
    public void odoberProduktZKosika(String nazovProduktu) {
        By tlacidloOdobrat = By.xpath(
            "//div[text()='" + nazovProduktu + "']/ancestor::div[@class='cart_item']//button[text()='Remove']"
        );
        klikni(tlacidloOdobrat);
    }

    @Step("Kliknutie na tlačidlo Pokračovať v nákupe")
    public void klikniPokracovatVNakupe() {
        klikni(tlacidloPokracovatVNakupe);
    }

    @Step("Prechod do pokladne (Checkout)")
    public void klikniCheckout() {
        klikni(tlacidloCheckout);
    }
}