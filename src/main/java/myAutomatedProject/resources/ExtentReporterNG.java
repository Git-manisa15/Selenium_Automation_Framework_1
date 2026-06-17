package myAutomatedProject.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

/**
 * Utility to configure and provide a shared ExtentReports instance used by
 * the test listeners to log test results and attach screenshots.
 */
public class ExtentReporterNG {

	/**
	 * Creates and returns a configured ExtentReports object. The HTML report
	 * file is placed under the project's reports/ folder.
	 *
	 * @return configured ExtentReports instance
	 */
	public static ExtentReports getReportObject() {
		String path = System.getProperty("user.dir") + "\\reports\\index.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("Web Automation Results");
		reporter.config().setDocumentTitle("Test Results");

		ExtentReports extent = new ExtentReports();
		extent.attachReporter(reporter);
		// Add basic system info; extend as needed
		extent.setSystemInfo("Tester", "Manisa");
		return extent;
	}

}
