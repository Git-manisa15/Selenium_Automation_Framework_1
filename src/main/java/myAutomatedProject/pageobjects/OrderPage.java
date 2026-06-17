package myAutomatedProject.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import myAutomatedProject.AbstractComponents.AbstractComponents;

/**
 * Page object representing the Orders (order history) page.
 *
 * Provides methods to inspect past orders and verify whether a product
 * appears in the order history.
 */
public class OrderPage extends AbstractComponents {

	WebDriver driver;

	public OrderPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Checkout button (present on orders page if applicable)
	@FindBy(xpath = "//button[text()='Checkout']")
	WebElement checkout;

	// Table column that holds product names in the orders table
	@FindBy(css = "tr td:nth-child(3)")
	private List<WebElement> productNames;

	/**
	 * Clicks checkout after a short pause; kept for consistency with other
	 * page objects.
	 *
	 * @throws InterruptedException if sleep is interrupted
	 */
	public void goToCheckout() throws InterruptedException {
		sleep();
		checkout.click();
	}

	/**
	 * Verifies whether the specified product name appears in the order
	 * history. Logs found products to the console for debugging.
	 *
	 * @param productName product name to verify
	 * @return true if product found, false otherwise
	 */
	public Boolean VerifyOrderDisplay(String productName) {
		System.out.println("Expected Product = " + productName);
		System.out.println("Total products found = " + productNames.size());

		productNames.forEach(product ->
			System.out.println("Found Product = " + product.getText()));

		Boolean match = productNames.stream()
				.anyMatch(product -> product.getText().equalsIgnoreCase(productName));
		return match;
	}

}



