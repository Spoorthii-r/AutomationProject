package utilities;
import base.BaseTest;
import org.testng.*;
import com.aventstack.extentreports.*;

public class ListenerClass extends BaseTest implements ITestListener {

    ExtentReports extent = ExtentReportManager.getReport();
    ExtentTest test;

    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getName());
    }

    public void onTestSuccess(ITestResult result) {
        test.pass("Test Passed");
    }

    public void onTestFailure(ITestResult result) {
        test.fail("Test Failed");
        ScreenshotUtils.capture(driver, result.getName());
    }

    public void onFinish(ITestContext context) {
        extent.flush();
    }
}