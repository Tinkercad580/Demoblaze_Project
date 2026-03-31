package TestCases;

import POM.LoginPage;
import POM.HomePage;
import POM.ProductPage;
import POM.CartPage;
import POM.PlaceOrderPage;
import utilities.ExcelUtility;
import utilities.ExtentManager;
import utilities.Log4jUtility;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Tests_Cases {

    WebDriver      driver;
    LoginPage      loginPage;
    HomePage       homePage;
    ProductPage    productPage;
    CartPage       cartPage;
    PlaceOrderPage placeOrderPage;
    ExtentTest     extentTest;

    private static final String BASE_URL       = "https://www.demoblaze.com/index.html";
    private static final String SCREENSHOT_DIR = "screenshots/";

    private String username, password;
    private String name, country, city, card, month, year;

    // ── Screenshot Helper ─────────────────────────────────────────────────────

    public String takeScreenshot(String stepName) {
        try {
            Files.createDirectories(Paths.get(SCREENSHOT_DIR));
            String timestamp = new SimpleDateFormat("dd-MM-yyyy_HH-mm-ss").format(new Date());
            String fileName  = SCREENSHOT_DIR + stepName + "_" + timestamp + ".png";
            File   srcFile   = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(srcFile.toPath(), Paths.get(fileName));
            Log4jUtility.info("Screenshot saved: " + fileName);
            return fileName;
        } catch (IOException e) {
            Log4jUtility.error("Screenshot FAILED: " + e.getMessage());
            return "";
        }
    }

    // ── Setup ─────────────────────────────────────────────────────────────────

    @BeforeClass
    public void setUp() throws IOException {

        // Init Extent Reports
        ExtentManager.getInstance();
        Log4jUtility.info("ExtentReports initialized.");

        // Read LoginData from Excel
        ExcelUtility.openSheet("LoginData");
        username = ExcelUtility.getCellData(1, 0);
        password = ExcelUtility.getCellData(1, 1);
        Log4jUtility.info("Excel Read - Username: " + username + " | Password: " + password);
        System.out.println("Excel Read - Username: " + username + " | Password: " + password);

        // Read OrderData from Excel
        ExcelUtility.openSheet("OrderData");
        name    = ExcelUtility.getCellData(1, 0);
        country = ExcelUtility.getCellData(1, 1);
        city    = ExcelUtility.getCellData(1, 2);
        card    = ExcelUtility.getCellData(1, 3);
        month   = ExcelUtility.getCellData(1, 4);
        year    = ExcelUtility.getCellData(1, 5);
        Log4jUtility.info("Excel Read - Order: " + name + " | " + country + " | " + city + " | " + card + " | " + month + " | " + year);
        System.out.println("Excel Read - Order: " + name + " | " + country + " | " + city + " | " + card + " | " + month + " | " + year);

        // Launch Browser
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        driver         = new ChromeDriver(options);
        loginPage      = new LoginPage(driver);
        homePage       = new HomePage(driver);
        productPage    = new ProductPage(driver);
        cartPage       = new CartPage(driver);
        placeOrderPage = new PlaceOrderPage(driver);
        driver.get(BASE_URL);
        Log4jUtility.info("Browser launched. URL: " + BASE_URL);
    }

    // ── Test ──────────────────────────────────────────────────────────────────

    @Test
    public void testPlaceOrderFlow() throws InterruptedException, IOException {

        extentTest = ExtentManager.createTest(
                "testPlaceOrderFlow",
                "Login to Add 1 product from each category to View Cart to Place Order to Purchase");

        Log4jUtility.startTest("testPlaceOrderFlow");
        String testResult = "FAIL";

        try {

            // STEP 1: Login
            Log4jUtility.info("STEP 1: Opening login modal...");
            loginPage.clickNavLoginLink();
            Thread.sleep(1500);

            // Assert: modal opened
            Assert.assertTrue(
                driver.findElement(By.id("loginusername")).isDisplayed(),
                "STEP 1 ASSERT FAILED: Login modal did not open.");
            extentTest.log(Status.INFO, "Login modal opened.");
            Log4jUtility.info("Login modal is visible.");

            loginPage.enterUsername(username);
            loginPage.enterPassword(password);
            loginPage.clickLoginSubmitButton();
            Thread.sleep(2000);

            // Assert: welcome text contains Welcome + username
            String welcomeText = loginPage.getWelcomeUserText();
            Assert.assertTrue(welcomeText.contains("Welcome"),
                "STEP 1 ASSERT FAILED: Welcome text not shown. Actual: " + welcomeText);
            Assert.assertTrue(welcomeText.contains(username),
                "STEP 1 ASSERT FAILED: Username not in welcome text. Actual: " + welcomeText);

            String ss1 = takeScreenshot("Step1_Login_Success");
            extentTest.pass("STEP 1 PASSED: Login successful. " + welcomeText);
            extentTest.addScreenCaptureFromPath(ss1, "Login Success");
            Log4jUtility.pass("STEP 1: " + welcomeText);
            System.out.println("STEP 1 PASSED: Logged in. " + welcomeText);

            // STEP 2: Phones - Samsung galaxy s6
            Log4jUtility.info("STEP 2: Phones category...");
            homePage.clickPhonesCategory();
            Thread.sleep(2000);

            // Assert: products loaded in phones
            Assert.assertTrue(homePage.getProductCount() > 0,
                "STEP 2 ASSERT FAILED: No products in Phones category.");
            extentTest.log(Status.INFO, "Phones loaded. Count: " + homePage.getProductCount());

            homePage.clickProductByName("Samsung galaxy s6");
            Thread.sleep(2000);

            // Assert: correct product opened
            String phoneName = productPage.getProductName();
            Assert.assertEquals(phoneName, "Samsung galaxy s6",
                "STEP 2 ASSERT FAILED: Wrong product. Actual: " + phoneName);

            String ss2 = takeScreenshot("Step2_Phone_ProductPage");
            extentTest.log(Status.INFO, "Phone: " + phoneName + " | " + productPage.getProductPrice());
            extentTest.addScreenCaptureFromPath(ss2, "Phone Product Page");

            productPage.clickAddToCart();
            String phoneAlert = productPage.acceptProductAddedAlert();

            // Assert: add to cart alert fired
            Assert.assertTrue(phoneAlert.contains("Product added"),
                "STEP 2 ASSERT FAILED: Alert unexpected. Actual: " + phoneAlert);

            extentTest.pass("STEP 2 PASSED: " + phoneName + " added to cart.");
            Log4jUtility.pass("STEP 2: " + phoneName + " added. Alert: " + phoneAlert);
            System.out.println("STEP 2 PASSED: Phone added.");
            driver.get(BASE_URL);
            Thread.sleep(2000);

            // STEP 3: Laptops - Sony vaio i5
            Log4jUtility.info("STEP 3: Laptops category...");
            homePage.clickLaptopsCategory();
            Thread.sleep(2000);

            // Assert: products loaded in laptops
            Assert.assertTrue(homePage.getProductCount() > 0,
                "STEP 3 ASSERT FAILED: No products in Laptops category.");
            extentTest.log(Status.INFO, "Laptops loaded. Count: " + homePage.getProductCount());

            homePage.clickProductByName("Sony vaio i5");
            Thread.sleep(2000);

            // Assert: correct product opened
            String laptopName = productPage.getProductName();
            Assert.assertEquals(laptopName, "Sony vaio i5",
                "STEP 3 ASSERT FAILED: Wrong product. Actual: " + laptopName);

            String ss3 = takeScreenshot("Step3_Laptop_ProductPage");
            extentTest.log(Status.INFO, "Laptop: " + laptopName + " | " + productPage.getProductPrice());
            extentTest.addScreenCaptureFromPath(ss3, "Laptop Product Page");

            productPage.clickAddToCart();
            String laptopAlert = productPage.acceptProductAddedAlert();

            // Assert: add to cart alert fired
            Assert.assertTrue(laptopAlert.contains("Product added"),
                "STEP 3 ASSERT FAILED: Alert unexpected. Actual: " + laptopAlert);

            extentTest.pass("STEP 3 PASSED: " + laptopName + " added to cart.");
            Log4jUtility.pass("STEP 3: " + laptopName + " added. Alert: " + laptopAlert);
            System.out.println("STEP 3 PASSED: Laptop added.");
            driver.get(BASE_URL);
            Thread.sleep(2000);

            // STEP 4: Monitors - Apple monitor 24
            Log4jUtility.info("STEP 4: Monitors category...");
            homePage.clickMonitorsCategory();
            Thread.sleep(2000);

            // Assert: products loaded in monitors
            Assert.assertTrue(homePage.getProductCount() > 0,
                "STEP 4 ASSERT FAILED: No products in Monitors category.");
            extentTest.log(Status.INFO, "Monitors loaded. Count: " + homePage.getProductCount());

            homePage.clickProductByName("Apple monitor 24");
            Thread.sleep(2000);

            // Assert: correct product opened
            String monitorName = productPage.getProductName();
            Assert.assertEquals(monitorName, "Apple monitor 24",
                "STEP 4 ASSERT FAILED: Wrong product. Actual: " + monitorName);

            String ss4 = takeScreenshot("Step4_Monitor_ProductPage");
            extentTest.log(Status.INFO, "Monitor: " + monitorName + " | " + productPage.getProductPrice());
            extentTest.addScreenCaptureFromPath(ss4, "Monitor Product Page");

            productPage.clickAddToCart();
            String monitorAlert = productPage.acceptProductAddedAlert();

            // Assert: add to cart alert fired
            Assert.assertTrue(monitorAlert.contains("Product added"),
                "STEP 4 ASSERT FAILED: Alert unexpected. Actual: " + monitorAlert);

            extentTest.pass("STEP 4 PASSED: " + monitorName + " added to cart.");
            Log4jUtility.pass("STEP 4: " + monitorName + " added. Alert: " + monitorAlert);
            System.out.println("STEP 4 PASSED: Monitor added.");

            // STEP 5: Cart
            Log4jUtility.info("STEP 5: Navigating to Cart page...");
            cartPage.clickCartNavLink();
            Thread.sleep(3000);

            // Assert: cart not empty and has at least 3 items
            int cartCount = cartPage.getCartItemCount();
            Assert.assertTrue(cartCount > 0,
                "STEP 5 ASSERT FAILED: Cart is empty.");
            Assert.assertTrue(cartCount >= 3,
                "STEP 5 ASSERT FAILED: Expected >= 3 items. Found: " + cartCount);

            String total = cartPage.getTotalPrice();
            Assert.assertFalse(total.isEmpty(),
                "STEP 5 ASSERT FAILED: Total price is empty.");

            cartPage.printCartItems();
            String ss5 = takeScreenshot("Step5_Cart_Page");
            extentTest.pass("STEP 5 PASSED: Cart items = " + cartCount + " | Total = $" + total);
            extentTest.addScreenCaptureFromPath(ss5, "Cart Page");
            Log4jUtility.pass("STEP 5: Cart items = " + cartCount + " | Total = $" + total);
            System.out.println("STEP 5 PASSED: Cart loaded. Items = " + cartCount);

            // STEP 6: Place Order modal
            Log4jUtility.info("STEP 6: Clicking Place Order button...");
            placeOrderPage.clickPlaceOrderButton();
            Thread.sleep(2000);

            // Assert: modal total label visible
            String modalTotal = placeOrderPage.getOrderModalTotal();
            Assert.assertFalse(modalTotal.isEmpty(),
                "STEP 6 ASSERT FAILED: Modal total is empty.");
            Assert.assertTrue(modalTotal.contains("Total"),
                "STEP 6 ASSERT FAILED: Modal label unexpected. Actual: " + modalTotal);

            String ss6 = takeScreenshot("Step6_PlaceOrder_Modal_Opened");
            extentTest.pass("STEP 6 PASSED: Order modal opened. " + modalTotal);
            extentTest.addScreenCaptureFromPath(ss6, "Place Order Modal");
            Log4jUtility.pass("STEP 6: Modal opened. " + modalTotal);
            System.out.println("STEP 6 PASSED: Modal opened. " + modalTotal);

            // STEP 7: Fill form from Excel
            Log4jUtility.info("STEP 7: Filling order form from Excel data...");
            placeOrderPage.fillOrderForm(name, country, city, card, month, year);

            String ss7 = takeScreenshot("Step7_OrderForm_Filled");
            extentTest.pass("STEP 7 PASSED: Form filled. Name=" + name + " | Country=" + country + " | City=" + city);
            extentTest.addScreenCaptureFromPath(ss7, "Order Form Filled");
            Log4jUtility.pass("STEP 7: Form filled. Name=" + name + " | Country=" + country + " | City=" + city + " | Card=" + card + " | Month=" + month + " | Year=" + year);
            System.out.println("STEP 7 PASSED: Form filled from Excel.");

            // STEP 8: Purchase
            Log4jUtility.info("STEP 8: Clicking Purchase button...");
            placeOrderPage.clickPurchaseButton();
            Thread.sleep(3000);

            // STEP 9: Verify confirmation popup
            String confirmTitle   = placeOrderPage.getConfirmationTitle();
            String confirmDetails = placeOrderPage.getConfirmationDetails();

            // Assert: confirmation title
            Assert.assertNotNull(confirmTitle,
                "STEP 9 ASSERT FAILED: Confirmation title is null.");
            Assert.assertTrue(confirmTitle.contains("Thank you"),
                "STEP 9 ASSERT FAILED: Title unexpected. Actual: " + confirmTitle);

            // Assert: confirmation details contain card and name
            Assert.assertTrue(confirmDetails.contains(card),
                "STEP 9 ASSERT FAILED: Card number missing in confirmation details.");
            Assert.assertTrue(confirmDetails.contains(name),
                "STEP 9 ASSERT FAILED: Name missing in confirmation details.");

            String ss9 = takeScreenshot("Step9_Purchase_Confirmation_Popup");
            extentTest.pass("STEP 9 PASSED: Purchase confirmed. " + confirmTitle);
            extentTest.log(Status.INFO, "Order Details: " + confirmDetails.replace("\n", " | "));
            extentTest.addScreenCaptureFromPath(ss9, "Purchase Confirmation");
            Log4jUtility.pass("STEP 9: " + confirmTitle);
            Log4jUtility.info("Order Details: " + confirmDetails);
            System.out.println("STEP 9: Title   = " + confirmTitle);
            System.out.println("STEP 9: Details = " + confirmDetails);
            System.out.println("STEP 9 PASSED: Purchase confirmed.");

            // STEP 10: Dismiss popup
            placeOrderPage.clickConfirmationOk();
            Thread.sleep(2000);

            String ss10 = takeScreenshot("Step10_After_Confirmation_OK");
            extentTest.pass("STEP 10 PASSED: Confirmation popup dismissed.");
            extentTest.addScreenCaptureFromPath(ss10, "After Confirmation OK");
            Log4jUtility.pass("STEP 10: Popup dismissed.");
            System.out.println("STEP 10 PASSED: Popup dismissed.");

            testResult = "PASS";
            extentTest.pass("TEST PASSED: Full place order flow completed successfully.");
            Log4jUtility.pass("TEST PASSED: Full place order flow completed.");
            System.out.println("TEST PASSED: Full place order flow completed.");

        } catch (AssertionError | Exception e) {
            String ssFail = takeScreenshot("FAILED_Screenshot");
            extentTest.fail("TEST FAILED: " + e.getMessage());
            if (!ssFail.isEmpty()) extentTest.addScreenCaptureFromPath(ssFail, "Failure Screenshot");
            Log4jUtility.fail("TEST FAILED: " + e.getMessage());
            System.out.println("TEST FAILED: " + e.getMessage());
            Assert.fail(e.getMessage());

        } finally {
            // Write PASS or FAIL back to Excel
            ExcelUtility.setCellData("OrderData", 1, 6, testResult);
            Log4jUtility.info("Excel Result Written: " + testResult);
            System.out.println("Excel Result Written: " + testResult + " to OrderData sheet, Row 1, Col 6");
        }
    }

    // ── Teardown ──────────────────────────────────────────────────────────────

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            Log4jUtility.info("Browser closed.");
            System.out.println("Browser closed.");
        }
        // Flush ExtentReport - generates HTML in reports/
        ExtentManager.flush();
        Log4jUtility.endTest("testPlaceOrderFlow");
        Log4jUtility.info("ExtentReport saved in reports/ folder.");
        System.out.println("ExtentReport saved in reports/ folder.");
    }
}