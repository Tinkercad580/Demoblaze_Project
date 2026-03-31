package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentManager {

    private static ExtentReports extent;
    private static ExtentTest    test;

    /**
     * Initializes ExtentReports — call once in @BeforeSuite or @BeforeClass
     */
    public static ExtentReports getInstance() {
        if (extent == null) {
            String timestamp  = new SimpleDateFormat("dd-MM-yyyy_HH-mm-ss").format(new Date());
            String reportPath = "reports/ExtentReport_" + timestamp + ".html";

            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            spark.config().setTheme(Theme.STANDARD);
            spark.config().setDocumentTitle("DemoBlaze Test Report");
            spark.config().setReportName("Automation Test Results");
            spark.config().setTimeStampFormat("dd MMM yyyy HH:mm:ss");

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Tester",      "Satish Prajapati");
            extent.setSystemInfo("Application", "DemoBlaze");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Browser",     "Chrome");
        }
        return extent;
    }

    /**
     * Creates a new test node in the report — call at start of each @Test
     */
    public static ExtentTest createTest(String testName, String description) {
        test = getInstance().createTest(testName, description);
        return test;
    }

    /**
     * Returns the current test instance
     */
    public static ExtentTest getTest() {
        return test;
    }

    /**
     * Flushes the report — call in @AfterSuite or @AfterClass
     */
    public static void flush() {
        if (extent != null) {
            extent.flush();
        }
    }
}