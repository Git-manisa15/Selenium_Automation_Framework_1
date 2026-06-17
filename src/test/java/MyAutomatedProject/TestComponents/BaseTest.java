package MyAutomatedProject.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import myAutomatedProject.pageobjects.LandingPage;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

/**
 * BaseTest contains common test setup and teardown logic as well as
 * utility methods shared across tests (JSON data reading, screenshots,
 * driver initialization).
 *
 * All test classes should extend this class to inherit browser setup
 * and common helpers.
 */
public class BaseTest {

	public WebDriver driver;
	public LandingPage landingPage;

	/**
	 * Initializes WebDriver based on configuration in
	 * GlobalData.properties. Currently supports Chrome. Returns a
	 * configured WebDriver instance.
	 *
	 * @return initialized WebDriver
	 * @throws IOException when config file cannot be read
	 */
	public WebDriver initializeDriver() throws IOException {
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")
				+ "\\src\\main\\java\\myAutomatedProject\\resources\\GlobalData.properties");
		prop.load(fis);
		String browsername = prop.getProperty("browser");

		if (browsername.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browsername.equalsIgnoreCase("firefox")) {
			// firefox: add implementation if required
		} else if (browsername.equalsIgnoreCase("edge")) {
			// edge: add implementation if required
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		return driver;
	}

	/**
	 * Reads JSON file at 'filepath' and converts it into a
	 * List<HashMap<String,String>> using Jackson. Used by DataProviders
	 * to feed parameterized tests.
	 *
	 * @param filepath path to JSON file
	 * @param utf8     charset (not used explicitly here but kept for API)
	 * @return list of maps representing JSON array elements
	 * @throws IOException when file cannot be read or parsed
	 */
	public List<HashMap<String, String>> getJsonDatatoMap(String filepath, Charset utf8) throws IOException {
		String jsonContent = FileUtils.readFileToString(new File(filepath));
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(jsonContent,
				new TypeReference<List<HashMap<String, String>>>() {
				});
		return data;
	}

	/**
	 * Capture a screenshot and save it to the reports folder. Returns the
	 * saved file path so it can be attached to reports.
	 *
	 * @param testCaseName name to use for screenshot file
	 * @param driver       WebDriver instance
	 * @return path to saved screenshot file
	 * @throws IOException when file operations fail
	 */
	public String getScreenshot(String testCaseName, WebDriver driver) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";
	}

	/**
	 * Launches the application before each test method. Ensures the
	 * landing page is returned for immediate interactions.
	 *
	 * @return LandingPage object
	 * @throws IOException when driver initialization fails
	 */
	@BeforeMethod(alwaysRun = true)
	public LandingPage launchApplication() throws IOException {
		driver = initializeDriver();
		landingPage = new LandingPage(driver);
		landingPage.goTo();
		return landingPage;
	}

	/**
	 * Closes the browser after each test method.
	 */
	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		driver.close();
	}

}
