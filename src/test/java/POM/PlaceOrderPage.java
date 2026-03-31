package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PlaceOrderPage {

    WebDriver driver;

    // Constructor
    public PlaceOrderPage(WebDriver driver) {
        this.driver = driver;
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    // ── Locators ──────────────────────────────────────────────────────────────

    // Place Order button on cart page
    By placeOrderBtn = By.xpath("//button[text()='Place Order']");

    // Order modal fields
    By orderTotalLabel = By.id("totalm");
    By nameField       = By.id("name");
    By countryField    = By.id("country");
    By cityField       = By.id("city");
    By cardField       = By.id("card");
    By monthField      = By.id("month");
    By yearField       = By.id("year");

    // Modal buttons
    By purchaseBtn     = By.xpath("//button[text()='Purchase']");
    By closeModalBtn   = By.xpath("//button[text()='Close']");

    // Success confirmation popup after purchase
    // Shows: "Thank you for your purchase!" with order details
    By confirmationPopup    = By.cssSelector("div.sweet-alert");
    By confirmationTitle    = By.cssSelector("div.sweet-alert h2");
    By confirmationDetails  = By.cssSelector("div.sweet-alert p.lead");
    By confirmationOkBtn    = By.cssSelector("div.sweet-alert button.confirm");

    // ── Actions ───────────────────────────────────────────────────────────────

    /**
     * Clicks "Place Order" button on the cart page to open the order modal.
     */
    public void clickPlaceOrderButton() throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(placeOrderBtn).click();
    }

    /**
     * Returns the total shown inside the order modal (e.g. "Total: 760").
     */
    public String getOrderModalTotal() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(orderTotalLabel));
        return driver.findElement(orderTotalLabel).getText();
    }

    /**
     * Fills in the Name field.
     */
    public void enterName(String name) throws InterruptedException {
        Thread.sleep(500);
        driver.findElement(nameField).clear();
        driver.findElement(nameField).sendKeys(name);
    }

    /**
     * Fills in the Country field.
     */
    public void enterCountry(String country) throws InterruptedException {
        Thread.sleep(500);
        driver.findElement(countryField).clear();
        driver.findElement(countryField).sendKeys(country);
    }

    /**
     * Fills in the City field.
     */
    public void enterCity(String city) throws InterruptedException {
        Thread.sleep(500);
        driver.findElement(cityField).clear();
        driver.findElement(cityField).sendKeys(city);
    }

    /**
     * Fills in the Credit Card field.
     */
    public void enterCard(String card) throws InterruptedException {
        Thread.sleep(500);
        driver.findElement(cardField).clear();
        driver.findElement(cardField).sendKeys(card);
    }

    /**
     * Fills in the Month field.
     */
    public void enterMonth(String month) throws InterruptedException {
        Thread.sleep(500);
        driver.findElement(monthField).clear();
        driver.findElement(monthField).sendKeys(month);
    }

    /**
     * Fills in the Year field.
     */
    public void enterYear(String year) throws InterruptedException {
        Thread.sleep(500);
        driver.findElement(yearField).clear();
        driver.findElement(yearField).sendKeys(year);
    }

    /**
     * Fills all order form fields in one call.
     */
    public void fillOrderForm(String name, String country, String city,
                               String card, String month, String year)
            throws InterruptedException {
        enterName(name);
        enterCountry(country);
        enterCity(city);
        enterCard(card);
        enterMonth(month);
        enterYear(year);
    }

    /**
     * Clicks the Purchase button to submit the order.
     */
    public void clickPurchaseButton() throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(purchaseBtn).click();
    }

    /**
     * Returns the confirmation popup title text ("Thank you for your purchase!").
     */
    public String getConfirmationTitle() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationTitle));
        return driver.findElement(confirmationTitle).getText();
    }

    /**
     * Returns the full order detail text from the confirmation popup.
     */
    public String getConfirmationDetails() {
        return driver.findElement(confirmationDetails).getText();
    }

    /**
     * Clicks the OK button on the confirmation popup to dismiss it.
     */
    public void clickConfirmationOk() throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(confirmationOkBtn).click();
    }
}