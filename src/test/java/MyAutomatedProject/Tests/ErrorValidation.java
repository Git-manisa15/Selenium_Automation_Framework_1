package MyAutomatedProject.Tests;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import MyAutomatedProject.TestComponents.BaseTest;
import MyAutomatedProject.TestComponents.Retry;
import myAutomatedProject.pageobjects.CartPage;
import myAutomatedProject.pageobjects.CheckOutPage;
import myAutomatedProject.pageobjects.ConfirmationPage;
import myAutomatedProject.pageobjects.LandingPage;
import myAutomatedProject.pageobjects.ProductCatalogue;

/**
 * Negative test that validates login error handling. Uses a retry
 * analyzer for transient failures.
 */
public class ErrorValidation extends BaseTest {

	@Test(groups = { "ErrorHandling" }, retryAnalyzer = Retry.class)
	public void loginErrorValidation() throws IOException, InterruptedException {
		// Attempt login with invalid credentials and verify the error
		landingPage.loginApplication("manisabeh19@gmail.com", "Ma12");
		Assert.assertEquals("Incorrect email password.", landingPage.getErrorMessage());

	}

}
