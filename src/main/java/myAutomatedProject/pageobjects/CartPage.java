package myAutomatedProject.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import myAutomatedProject.AbstractComponents.AbstractComponents;

/**
 * Page object for the shopping cart page.
 *
 * Provides actions related to cart operations, currently only checkout
 * navigation is implemented here.
 */
public class CartPage extends AbstractComponents {

	WebDriver driver;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Checkout button on the cart page
	@FindBy(xpath = "//button[text()='Checkout']")
	WebElement checkout;

	/**
	 * Performs a small wait and clicks the Checkout button to proceed to
	 * the checkout page.
	 *
	 * @throws InterruptedException if sleep is interrupted
	 */
	public void goToCheckout() throws InterruptedException {
		// brief pause to allow UI to stabilise before clicking
		sleep();
		checkout.click();
	}

}




