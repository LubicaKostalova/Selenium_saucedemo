package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Step;

public class P04_CheckoutPage extends BasePage {

    // Krok 1: Údaje zákazníka
    private final By poleMeno = By.xpath("//input[@id='first-name']");
    private final By polePriezvisko = By.xpath("//input[@id='last-name']");
    private final By polePsc = By.xpath("//input[@id='postal-code']");
    private final By tlacidloPokracovat = By.xpath("//input[@id='continue']");
    private final By chybovaHlaska = By.xpath("//h3[@data-test='error']");

    // Krok 2: Súhrn objednávky (Overview)
    private final By cenaBezDane = By.xpath("//div[@class='summary_subtotal_label']");
    private final By dan = By.xpath("//div[@class='summary_tax_label']");
    private final By celkovaCena = By.xpath("//div[@class='summary_total_label']");
    private final By tlacidloDokoncit = By.xpath("//button[@id='finish']");

    // Krok 3: Potvrdenie objednávky (Complete)
    private final By potvrdenieNadpis = By.xpath("//h2[@class='complete-header']");
    private final By tlacidloSpatDomov = By.xpath("//button[@id='back-to-products']");

    public P04_CheckoutPage(WebDriver driver) {
        super(driver);
    }

    // Metódy pre Krok 1
    @Step("Vyplnenie údajov zákazníka: {meno} {priezvisko}, PSČ: {psc}")
    public void vyplnUdajeZakaznika(String meno, String priezvisko, String psc) {
        napisText(poleMeno, meno);
        napisText(polePriezvisko, priezvisko);
        napisText(polePsc, psc);
    }

    @Step("Kliknutie na tlačidlo Pokračovať v objednávke")
    public void klikniPokracovat() {
        klikni(tlacidloPokracovat);
    }

    @Step("Získanie chybovej hlášky v pokladni")
    public String ziskajChybovuHlasku() {
        return ziskajText(chybovaHlaska);
    }

    // Metódy pre Krok 2
    @Step("Získanie ceny bez dane zo súhrnu")
    public String ziskajCenuBezDane() {
        return ziskajText(cenaBezDane);
    }

    @Step("Získanie výšky dane zo súhrnu")
    public String ziskajDan() {
        return ziskajText(dan);
    }

    @Step("Získanie celkovej ceny objednávky")
    public String ziskajCelkovuCenu() {
        return ziskajText(celkovaCena);
    }

    @Step("Potvrdenie a dokončenie objednávky (Finish)")
    public void klikniDokoncitObjednavku() {
        klikni(tlacidloDokoncit);
    }

    // Metódy pre Krok 3
    @Step("Získanie textu potvrdenia o úspešnej objednávke")
    public String ziskajTextPotvrdenia() {
        return ziskajText(potvrdenieNadpis);
    }

    @Step("Návrat z potvrdenia objednávky späť na produkty")
    public void klikniSpatNaProdukty() {
        klikni(tlacidloSpatDomov);
    }
}