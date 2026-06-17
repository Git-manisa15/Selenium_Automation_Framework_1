package myAutomatedProject.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import myAutomatedProject.AbstractComponents.AbstractComponents;

/**
 * Page object representing the product catalogue (product listing) page.
 *
 * Responsibilities:
 * - Expose methods to retrieve product cards
 * - Locate a product by name
 * - Add a product to the cart
 *
 * This class relies on shared helpers from AbstractComponents for waits
 * and scrolling.
 */
public class ProductCatalogue extends AbstractComponents {

	WebDriver driver;

	public ProductCatalogue(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Product card list (each card has product details)
	@FindBy(css = ".mb-3")
	List<WebElement> products;

	// Locator for waiting until product cards are present
	By productsBy = By.cssSelector(".mb-3");

	// Locator to find the Add to Cart button inside a product card
	By addToCart = By.cssSelector(".card-body button:last-of-type");

	// Toast message that appears after adding to cart; used for synchronization
	By toastMessage = By.cssSelector("#toast-container");

	/**
	 * Returns the list of product card WebElements after waiting for them to
	 * appear.
	 *
	 * @return list of product WebElements
	 */
	public List<WebElement> getProductlist() {
		waitForElementToAppear(productsBy);
		return products;
	}

	/**
	 * Finds and returns the product card WebElement for the given product
	 * name. Returns null if not found.
	 *
	 * @param productName exact product name to look for
	 * @return WebElement representing the product card or null
	 */
	public WebElement getProductByName(String productName) {
		WebElement prod = products.stream()
				.filter(s -> s.findElement(By.cssSelector("b")).getText().equalsIgnoreCase(productName))
				.findFirst().orElse(null);
		return prod;
	}

	/**
	 * Clicks the add-to-cart button for the given product.
	 * Uses toastMessage and sleep to synchronise with client-side UI.
	 *
	 * @param productName product to add to cart
	 * @throws InterruptedException if sleep is interrupted
	 */
	public void addProductToCart(String productName) throws InterruptedException {
		WebElement prod = getProductByName(productName);
		prod.findElement(addToCart).click();
		waitForElementToAppear(toastMessage);
		// small pause to allow UI animations to finish
		sleep();
		// scroll to ensure page stability for next steps
		scroll1();
	}

}
