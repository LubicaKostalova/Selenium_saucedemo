/* 
Čo budeme na stránke inventory.html testovať?

• Zobrazenie obsahu: Overenie, že sa po prihlásení načíta presne 6 produktov a nadpis Products.
• Pridanie a odobranie z košíka: Kliknutie na Add to cart zmení tlačidlo na Remove a aktualizuje odznak počtu položiek na ikone košíka (1, 2, zmiznutie odznaku po odobraní).
• Zoradenie produktov (Filter):
	• Podľa názvu (A -> Z, Z -> A)
	• Podľa ceny (od najnižšej po najvyššiu, od najvyššej po najnižšiu)
• Otvorenie detailu produktu: Kliknutie na názov produktu presmeruje na jeho detail.
• Odhlásenie (Logout): Otvorenie bočného menu a kliknutie na Logout vráti používateľa na prihlasovaciu obrazovku.
 * */
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import io.qameta.allure.Step;

import java.util.ArrayList;
import java.util.List;

public class P02_InventoryPage extends BasePage {

    // Lokátory (XPath)
    private final By nadpisStranky = By.xpath("//span[@class='title']");
    private final By zoznamProduktov = By.xpath("//div[@class='inventory_item']");
    private final By nazvyProduktov = By.xpath("//div[@class='inventory_item_name ']");
    private final By cenyProduktov = By.xpath("//div[@class='inventory_item_price']");
    private final By filterDropdown = By.xpath("//select[@data-test='product-sort-container']");
    private final By odznakKosika = By.xpath("//span[@class='shopping_cart_badge']");
    private final By ikonaKosika = By.xpath("//a[@class='shopping_cart_link']");
    private final By menuTlacidlo = By.xpath("//button[@id='react-burger-menu-btn']");
    private final By odhlasitOdkaz = By.xpath("//a[@id='logout_sidebar_link']");

    public P02_InventoryPage(WebDriver driver) {
        super(driver);
    }

    @Step("Získanie nadpisu stránky produktov")
    public String ziskajNadpis() {
        return ziskajText(nadpisStranky);
    }

    @Step("Zistenie počtu zobrazených produktov")
    public int ziskajPocetProduktov() {
        cakajNaZobrazenie(zoznamProduktov);
        return driver.findElements(zoznamProduktov).size();
    }

    @Step("Pridanie produktu '{nazovProduktu}' do košíka")
    public void pridajProduktDoKosikaPodlaNazvu(String nazovProduktu) {
        By tlacidloPridat = By.xpath(
            "//div[text()='" + nazovProduktu + "']/ancestor::div[@class='inventory_item']//button[text()='Add to cart']"
        );
        klikni(tlacidloPridat);
    }

    @Step("Odobranie produktu '{nazovProduktu}' z košíka")
    public void odoberProduktZKosikaPodlaNazvu(String nazovProduktu) {
        By tlacidloOdobrat = By.xpath(
            "//div[text()='" + nazovProduktu + "']/ancestor::div[@class='inventory_item']//button[text()='Remove']"
        );
        klikni(tlacidloOdobrat);
    }

    @Step("Získanie počtu položiek na ikone košíka")
    public String ziskajPocetVKosiku() {
        return ziskajText(odznakKosika);
    }

    @Step("Overenie či je zobrazený odznak s počtom položiek v košíku")
    public boolean jeOdznakKosikaZobrazeny() {
        return !driver.findElements(odznakKosika).isEmpty();
    }

    @Step("Zoradenie produktov podľa filtra: {hodnota}")
    public void zoradProduktyPodlaHodnoty(String hodnota) {
        WebElement dropdownElement = cakajNaZobrazenie(filterDropdown);
        Select select = new Select(dropdownElement);
        select.selectByValue(hodnota);
    }

    @Step("Načítanie zoznamu názvov všetkých produktov")
    public List<String> ziskajVsetkyNazvyProduktov() {
        List<WebElement> elementy = driver.findElements(nazvyProduktov);
        List<String> nazvy = new ArrayList<>();
        for (WebElement el : elementy) {
            nazvy.add(el.getText());
        }
        return nazvy;
    }

    @Step("Načítanie zoznamu cien všetkých produktov")
    public List<Double> ziskajVsetkyCenyProduktov() {
        List<WebElement> elementy = driver.findElements(cenyProduktov);
        List<Double> ceny = new ArrayList<>();
        for (WebElement el : elementy) {
            String cenaText = el.getText().replace("$", "");
            ceny.add(Double.parseDouble(cenaText));
        }
        return ceny;
    }

    @Step("Otvorenie detailu produktu '{nazovProduktu}'")
    public void otvorDetailProduktu(String nazovProduktu) {
        By odkazProduktu = By.xpath("//div[text()='" + nazovProduktu + "']");
        klikni(odkazProduktu);
    }

    @Step("Otvorenie nákupného košíka")
    public void otvorKosik() {
        klikni(ikonaKosika);
    }

    @Step("Odhlásenie používateľa cez bočné menu")
    public void odhlasSa() {
        klikni(menuTlacidlo);
        klikni(odhlasitOdkaz);
    }
}