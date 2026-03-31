package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CartPage {

    WebDriver driver;

    // Constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    // ── Locators ──────────────────────────────────────────────────────────────

    // Navbar Cart link
    By cartNavLink = By.id("cartur");

    // Cart table rows (each product row in cart)
    By cartItemRows   = By.cssSelector("#tbodyid tr");

    // Product title cells inside cart table
    By cartItemTitles = By.cssSelector("#tbodyid tr td:nth-child(2)");

    // Price cells inside cart table
    By cartItemPrices = By.cssSelector("#tbodyid tr td:nth-child(3)");

    // Total price at bottom
    By totalPrice = By.id("totalp");

    // Delete link for a row — built dynamically per row
    // Each row has <a onclick="deleteItem(id)">Delete</a>

    // ── Actions ───────────────────────────────────────────────────────────────

    /**
     * Clicks the Cart link in the navbar to navigate to cart.html
     */
    public void clickCartNavLink() throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(cartNavLink).click();
    }

    /**
     * Waits for cart items to load and returns all cart row WebElements.
     */
    public List<WebElement> getCartItems() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartItemRows));
        return driver.findElements(cartItemRows);
    }

    /**
     * Returns count of products in the cart.
     */
    public int getCartItemCount() {
        return getCartItems().size();
    }

    /**
     * Prints all cart item names and prices to console.
     */
    public void printCartItems() {
        List<WebElement> titles = driver.findElements(cartItemTitles);
        List<WebElement> prices = driver.findElements(cartItemPrices);

        System.out.println("---- Cart Items ----");
        for (int i = 0; i < titles.size(); i++) {
            System.out.println("  Item " + (i + 1) + ": "
                    + titles.get(i).getText()
                    + " | $" + prices.get(i).getText());
        }
        System.out.println("  Total: $" + getTotalPrice());
        System.out.println("--------------------");
    }

    /**
     * Returns the total price string shown at the bottom of the cart.
     */
    public String getTotalPrice() {
        return driver.findElement(totalPrice).getText();
    }
}