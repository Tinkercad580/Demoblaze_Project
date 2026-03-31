package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomePage {

    WebDriver driver;

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    // ── Locators ──────────────────────────────────────────────────────────────

    // Category links
    By phonesCategory    = By.xpath("//a[@onclick=\"byCat('phone')\"]");
    By laptopsCategory   = By.xpath("//a[@onclick=\"byCat('notebook')\"]");
    By monitorsCategory  = By.xpath("//a[@onclick=\"byCat('monitor')\"]");

    // Product card titles inside the grid
    By productCards      = By.cssSelector("#tbodyid .card");
    By productTitles     = By.cssSelector("#tbodyid .card-title a");

    // Pagination
    By nextPageBtn       = By.id("next2");
    By prevPageBtn       = By.id("prev2");

    // ── Actions ───────────────────────────────────────────────────────────────

    public void clickPhonesCategory() throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(phonesCategory).click();
    }

    public void clickLaptopsCategory() throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(laptopsCategory).click();
    }

    public void clickMonitorsCategory() throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(monitorsCategory).click();
    }

    /**
     * Returns the count of product cards currently displayed on the page.
     */
    public int getProductCount() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(productCards));
        return driver.findElements(productCards).size();
    }

    /**
     * Returns a list of all product title strings visible on the page.
     */
    public List<WebElement> getProductTitles() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(productTitles));
        return driver.findElements(productTitles);
    }

    /**
     * Clicks a product by its visible name text.
     */
    public void clickProductByName(String productName) throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(
            By.xpath("//a[@class='hrefch' and text()='" + productName + "']")
        ).click();
    }

    public void clickNextPage() throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(nextPageBtn).click();
    }

    public void clickPrevPage() throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(prevPageBtn).click();
    }
}