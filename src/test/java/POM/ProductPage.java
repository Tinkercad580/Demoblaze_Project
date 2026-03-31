package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage {

    WebDriver driver;

    // Constructor
    public ProductPage(WebDriver driver) {
        this.driver = driver;
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    // ── Locators ──────────────────────────────────────────────────────────────

    By productName  = By.cssSelector("h2.name");
    By productPrice = By.cssSelector("h3.price-container");
    By addToCartBtn = By.xpath("//a[text()='Add to cart']");

    // ── Actions ───────────────────────────────────────────────────────────────

    /**
     * Returns the product name displayed on the product detail page.
     */
    public String getProductName() {
        return driver.findElement(productName).getText();
    }

    /**
     * Returns the product price displayed on the product detail page.
     */
    public String getProductPrice() {
        return driver.findElement(productPrice).getText();
    }

    /**
     * Clicks the "Add to cart" button.
     */
    public void clickAddToCart() throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(addToCartBtn).click();
    }

    /**
     * Accepts the "Product added." alert that appears after clicking Add to cart.
     * Returns the alert text for assertion.
     */
    public String acceptProductAddedAlert() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.alertIsPresent());
        String alertText = driver.switchTo().alert().getText();
        driver.switchTo().alert().accept();
        return alertText;
    }
}