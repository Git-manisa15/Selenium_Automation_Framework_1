package myAutomatedProject.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import myAutomatedProject.pageobjects.OrderPage;

/**
 * AbstractComponents provides reusable helper methods and common page
 * interactions that are shared across multiple page objects.
 *
 * Purpose:
 * - Centralize wait/scroll/sleep utilities
 * - Provide navigation helpers (goToCart, goToOrdersPage)
 * - Reduce duplication across page object classes
 */
public class AbstractComponents {

	WebDriver driver;

	/**
	 * Constructor initializes PageFactory elements for subclasses.
	 *
	 * @param driver WebDriver instance passed from tests
	 */
	public AbstractComponents(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Common header elements used for navigation between pages
	@FindBy(css = "[routerlink*='cart']")
	WebElement cartHeader;

	@FindBy(css = "[routerlink*='myorders']")
	WebElement ordersHeader;

	/**
	 * Wait for an element matching the provided locator to be visible.
	 * Currently this helper uses a 5 second explicit wait.
	 *
	 * @param findBy locator to wait for
	 */
	public void waitForElementToAppear(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}

	/**
	 * Wait for the given WebElement to become visible.
	 *
	 * @param element WebElement to wait for
	 */
	public void waitForWebElementToAppear(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	/**
	 * Utility sleep used for simple synchronization points. Prefer explicit
	 * waits where possible; use sleep only for short, unavoidable pauses.
	 *
	 * @throws InterruptedException if thread is interrupted
	 */
	public void sleep() throws InterruptedException {
		Thread.sleep(3000L);
	}

	/**
	 * Scroll down the page by a large offset (used to reveal elements at
	 * page bottom).
	 */
	public void scroll1() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,5000)");
	}

	/**
	 * Slight scroll used to nudge the page (useful for small popups or
	 * bringing messages into view).
	 */
	public void scroll2() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,50)");
	}

	/**
	 * Clicks on the cart header and performs a short wait/scroll to ensure
	 * the cart page is fully visible.
	 *
	 * @throws InterruptedException when sleep is interrupted
	 */
	public void goToCart() throws InterruptedException {
		cartHeader.click();
		sleep();
		scroll1();
	}

	/**
	 * Clicks the Orders link in the header and returns the corresponding
	 * OrderPage object.
	 *
	 * @return OrderPage object for further interactions
	 * @throws InterruptedException if interrupted while waiting
	 */
	public OrderPage goToOrdersPage() throws InterruptedException {
		ordersHeader.click();
		OrderPage orderPage = new OrderPage(driver);
		return orderPage;
	}

}
