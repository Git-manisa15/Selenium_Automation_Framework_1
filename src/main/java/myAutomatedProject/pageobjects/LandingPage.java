package myAutomatedProject.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import myAutomatedProject.AbstractComponents.AbstractComponents;

/**
 * Page object for the landing / login page.
 *
 * Encapsulates login interactions and error message retrieval. Uses
 * PageFactory annotations for element lookup and inherits common helpers
 * from AbstractComponents.
 */
public class LandingPage extends AbstractComponents {

	WebDriver driver;

	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Email input field on the login form
	@FindBy(id = "userEmail")
	WebElement userEmail;

	// Password input field on the login form
	@FindBy(id = "userPassword")
	WebElement userPasswordEle;

	// Login button
	@FindBy(id = "login")
	WebElement submit;

	// Error message area (e.g. invalid credentials)
	@FindBy(css = "[class*='flyInOut']")
	WebElement errorMessage;

	/**
	 * Performs login using provided credentials.
	 *
	 * @param email    user email
	 * @param password user password
	 */
	public void loginApplication(String email, String password) {
		userEmail.sendKeys(email);
		userPasswordEle.sendKeys(password);
		submit.click();
	}

	/**
	 * Navigates to the application landing URL.
	 */
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client");
	}

	/**
	 * Scrolls slightly then waits for the error message to appear and
	 * returns its text. Used for negative-login validation.
	 *
	 * @return visible error message text
	 * @throws InterruptedException if sleep is interrupted
	 */
	public String getErrorMessage() throws InterruptedException {
		scroll2();
		waitForWebElementToAppear(errorMessage);
		return errorMessage.getText();
	}

}



