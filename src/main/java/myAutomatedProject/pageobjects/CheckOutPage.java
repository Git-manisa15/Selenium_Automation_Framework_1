package myAutomatedProject.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import myAutomatedProject.AbstractComponents.AbstractComponents;

/**
 * Page object for the checkout page.
 *
 * Responsibilities:
 * - Enter/select country for shipping
 * - Submit the order
 */
public class CheckOutPage extends AbstractComponents {

	WebDriver driver;

	public CheckOutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Country input where user types the destination country
	@FindBy(xpath = "//input[@placeholder='Select Country']")
	WebElement country;

	// Common suggestion option used after typing country
	@FindBy(css = ".ta-item:nth-of-type(2)")
	WebElement option;

	// Final submit button for completing checkout
	@FindBy(css = ".action__submit")
	WebElement submit;

	/**
	 * Enters the country name, performs a short scroll and sleep to allow
	 * suggestions to appear, then selects the suggested option.
	 *
	 * @param name country name to enter (e.g. "India")
	 * @throws InterruptedException if sleep is interrupted
	 */
	public void country(String name) throws InterruptedException {
		country.sendKeys(name);
		// Ensure suggestion list is visible
		scroll1();
		sleep();
		option.click();
	}

	/**
	 * Clicks the final submit button to complete the purchase.
	 */
	public void submit() {
		submit.click();
	}

}

	


