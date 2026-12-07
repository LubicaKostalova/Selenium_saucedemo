package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import io.qameta.allure.Step;

public class P01_LoginPage extends BasePage {

    // Lokátory
	private final By polePouzivatelskeMeno = By.id("user-name");
    private final By poleHeslo = By.id("password");
    private final By tlacidloPrihlasit = By.id("login-button");
    private final By chybovaHlaska = By.xpath("//h3[@data-test='error']");    //private final By chybovaHlaska = By.cssSelector("h3[data-test='error']");
    private final By inventoryHeader = By.xpath("//span[@class='title']");    //private final By inventoryHeader = By.className("title");

    public P01_LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Zadanie používateľského mena: {meno}")
    public void zadajMeno(String meno) {
        napisText(polePouzivatelskeMeno, meno);
    }

    @Step("Zadanie hesla")
    public void zadajHeslo(String heslo) {
        napisText(poleHeslo, heslo);
    }

    @Step("Kliknutie na tlačidlo Prihlásiť sa")
    public void klikniPrihlasit() {
        klikni(tlacidloPrihlasit);
    }

    @Step("Prihlásenie používateľa '{meno}'")
    public void prihlasSa(String meno, String heslo) {
        zadajMeno(meno);
        zadajHeslo(heslo);
        klikniPrihlasit();
    }

    @Step("Získanie nadpisu stránky Inventory po prihlásení")
    public String ziskajNadpisInventory() {
        wait.until(ExpectedConditions.urlContains("/inventory.html"));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(inventoryHeader)).getText();
    }

    @Step("Získanie textu chybovej hlášky")
    public String ziskajChybovuHlasku() {
        return ziskajText(chybovaHlaska);
    }

    @Step("Overenie zobrazenia chybovej hlášky")
    public boolean jeChybaZobrazena() {
        return jeZobrazene(chybovaHlaska);
    }
}