package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        // Implicit wait applied globally
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    // ── Web Element Locators ──────────────────────────────────────────────────

    // Navbar "Log in" link that opens the modal
    By navLoginLink = By.id("login2");

    // Modal fields
    By loginUsernameField = By.id("loginusername");
    By loginPasswordField = By.id("loginpassword");

    // Modal footer buttons
    By loginSubmitBtn = By.xpath("//button[text()='Log in']");
    By closeModalBtn  = By.xpath("//button[text()='Close']");

    // Post-login indicator: navbar shows "Welcome <user>" text
    By welcomeUserText = By.id("nameofuser");

    // Logout link (visible after successful login)
    By logoutLink = By.id("logout2");

    // ── Page Actions ──────────────────────────────────────────────────────────

    /**
     * Clicks the "Log in" link in the navbar to open the login modal.
     */
    public void clickNavLoginLink() throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(navLoginLink).click();
    }

    /**
     * Enters the username into the login modal's username field.
     */
    public void enterUsername(String username) throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(loginUsernameField).clear();
        driver.findElement(loginUsernameField).sendKeys(username);
    }

    /**
     * Enters the password into the login modal's password field.
     */
    public void enterPassword(String password) throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(loginPasswordField).clear();
        driver.findElement(loginPasswordField).sendKeys(password);
    }

    /**
     * Clicks the "Log in" submit button inside the modal.
     */
    public void clickLoginSubmitButton() throws InterruptedException {
        Thread.sleep(1000);
        driver.findElement(loginSubmitBtn).click();
    }

    /**
     * Full login flow: opens modal → enters credentials → submits.
     */
    public void login(String username, String password) throws InterruptedException {
        clickNavLoginLink();
        enterUsername(username);
        enterPassword(password);
        clickLoginSubmitButton();
    }

    /**
     * Returns the "Welcome <username>" text shown in the navbar after login.
     * Uses an explicit wait on top of implicit wait for reliability.
     */
    public String getWelcomeUserText() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeUserText));
        return driver.findElement(welcomeUserText).getText();
    }

    /**
     * Clicks the "Log out" link in the navbar.
     */
    public void clickLogout() throws InterruptedException {
        Thread.sleep(2000);
        driver.findElement(logoutLink).click();
    }

    /**
     * Closes the login modal by clicking the "Close" button.
     */
    public void closeLoginModal() throws InterruptedException {
        Thread.sleep(500);
        driver.findElement(closeModalBtn).click();
    }
}