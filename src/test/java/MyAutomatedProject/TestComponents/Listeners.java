package MyAutomatedProject.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import myAutomatedProject.resources.ExtentReporterNG;

/**
 * TestNG listener that integrates ExtentReports with the test execution
 * lifecycle. Captures start/success/failure events and attaches screenshots
 * on failures.
 */
public class Listeners extends BaseTest implements ITestListener {

	ExtentTest test;

	// Shared ExtentReports instance
	ExtentReports extent = ExtentReporterNG.getReportObject();

	@Override
	public void onTestStart(ITestResult result) {
		// Called when a test starts; create an Extent test node for logging
		ITestListener.super.onTestStart(result);
		test = extent.createTest(result.getMethod().getMethodName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// Mark the test as passed in the report
		ITestListener.super.onTestSuccess(result);
		test.log(Status.PASS, "Test Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		// Handle test failure: log throwable and capture screenshot
		ITestListener.super.onTestFailure(result);

		test.fail(result.getThrowable());

		try {
			// Retrieve the WebDriver instance from the test class to capture
			// a screenshot
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e1) {
			e1.printStackTrace();
		}

		// Screenshot capture and attach to report
		String filePath = null;
		try {
			filePath = getScreenshot(result.getMethod().getMethodName(), driver);
		} catch (IOException e) {
			e.printStackTrace();
		}
		test.addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		ITestListener.super.onTestSkipped(result);
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		// Test suite start
		ITestListener.super.onStart(context);
	}

	@Override
	public void onFinish(ITestContext context) {
		// Flush report data at end of test suite
		ITestListener.super.onFinish(context);
		extent.flush();
	}

}
