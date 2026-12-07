# Selenium_saucedemo

Automatizované UI testy pre webovú aplikáciu [SauceDemo](https://saucedemo.com) vytvorené v jazyku Java s využím nástrojov Selenium WebDriver, TestNG a Allure Report.

## O testovanej aplikácii (SauceDemo)

**SauceDemo** je cvičná webová aplikácia (e-shop) od spoločnosti Sauce Labs, ktorá slúži na tréning manuálneho a automatizovaného testovania softvéru.

Aplikácia simuluje bežný nákupný proces – od prihlásenia, cez prezeranie a triedenie katalógu produktov, správu nákupného košíka až po samotné dokončenie objednávky (checkout). Súčasťou aplikácie sú aj preddefinované používateľské účty s rôznym správaním, ktoré umožňujú overiť pozitívne aj negatívne testovacie scenáre:

* `standard_user` – štandardný používateľ bez obmedzení
* `locked_out_user` – zablokovaný účet (slúži na testovanie chybovej hlášky pri prihlásení)
* `problem_user` – účet s úmyselnými chybami v UI (napr. nesprávne obrázky produktov)


## Použité technológie

* **Jazyk:** Java 
* **Automatizácia prehliadača:** Selenium WebDriver
* **Testovací framework:** TestNG (`testng.xml`)
* **Build & správa závislostí:** Apache Maven (`pom.xml`)
* **Reporting:** Allure Report (`allure-2.29.0`)

## Štruktúra projektu

Projekt využíva návrhový vzor **Page Object Model (POM)**, ktorý oddeľuje logiku webových stránok od samotných testovacích scenárov:

```text
Selenium_saucedemo/
├── .allure/allure-2.29.0/                 # Lokálna inštalácia nástroja Allure pre generovanie reportov
├── src/
│   ├── main/java/pages/                   # Page Object triedy (elementy a metódy stránok)
│   │   ├── BasePage.java                  # Základná trieda so spoločnými metódami a WebDriverom
│   │   ├── P01_LoginPage.java             # Prihlasovacia stránka (Login)
│   │   ├── P02_InventoryPage.java         # Katalóg produktov a triedenie (Inventory)
│   │   ├── P03_CartPage.java              # Nákupný košík (Cart)
│   │   └── P04_CheckoutPage.java          # Proces dokončenia objednávky (Checkout)
│   └── test/java/tests/                   # Testovacie triedy (TestNG)
│       ├── BaseTest.java                  # Rodičovská trieda pre všetky testovacie triedy v balíčku "tests"
│       ├── T01_LoginTest.java             # Testy prihlásenia
│       ├── T02_InventoryTest.java         # Testy katalógu produktov
│       ├── T03_CartTest.java              # Testy nákupného košíka
│       └── T04_CheckoutTest.java          # End-to-end testy objednávky
├── pom.xml                                # Konfigurácia Mavenu a projektové závislosti
└── testng.xml                             # Konfigurácia testovacích sád (TestNG suite)
```

## Požiadavky pred spustením

* Nainštalovaný **Java Development Kit (JDK)**
* Nainštalovaný **Apache Maven** (alebo podpora Mavenu v IDE, napr. IntelliJ IDEA / Eclipse)
* Nainštalovaný webový prehliadač (napr. Google Chrome)

## Inštalácia

1. **Naklonovanie repozitára:**
   ```bash
   git clone https://github.com
   cd Selenium_saucedemo
   ```
2. Otvorte projekt v **Eclipse IDE** ako existujúci Maven projekt (*File -> Import -> Maven -> Existing Maven Projects*).

## Spustenie testov a generovanie Allure reportu

### V prostredí Eclipse IDE:

1. **Spustenie testov:**
   * Kliknite pravým tlačidlom myši na koreňový priečinok projektu.
   * Zvoľte **Run As -> Maven build...**
   * Do poľa **Goals** zadajte:
     ```text
     clean test
     ```
   * Kliknite na tlačidlo **Run**.

2. **Vygenerovanie a zobrazenie Allure reportu:**
   * Po dobehnutí testov znova kliknite pravým tlačidlom myši na koreňový priečinok projektu.
   * Zvoľte **Run As -> Maven build...**
   * Do poľa **Goals** zadajte:
     ```text
     allure:serve
     ```
   * Kliknite na tlačidlo **Run** (report sa automaticky vygeneruje a otvorí vo webovom prehliadači).

### Alternatívne cez terminál (Maven CLI):

```bash
mvn clean test
mvn allure:serve
```

## Pokryté testovacie scenáre

* Prihlásenie používateľa (platné aj neplatné prihlasovacie údaje)
* Pridanie a odstránenie produktov z nákupného košíka
* Dokončenie objednávky (Checkout proces)
* Filtrovanie a triedenie produktov

## Ukážky z Allure reportu

Po každom spustení testov sa generuje prehľadný **Allure Report**, ktorý vizualizuje úspešnosť testovacích sád, trvanie jednotlivých testov a detailný priebeh krokov (vrátane automatického priloženia snímky obrazovky v prípade zlyhania testu).

### 1. Prehľad výsledkov (Overview)
![Allure Report 01](allureReport_screenshots/AllureReport_01.png)

### 2. Testovacie sady a scenáre (Suites) - úspešný test
![Allure Report 02](allureReport_screenshots/AllureReport_02.png)

### 3. Testovacie sady a scenáre (Suites) - neúspešný test
![Allure Report 03](allureReport_screenshots/AllureReport_03.png)

### 4. Detail priebehu testu (Behaviors)
![Allure Report 04](allureReport_screenshots/AllureReport_04.png)

### 5. Detail krokov (Packages)
![Allure Report 05](allureReport_screenshots/AllureReport_05.png)

### 6. Grafy (Graphs)
![Allure Report 06](allureReport_screenshots/AllureReport_06.png)

  
