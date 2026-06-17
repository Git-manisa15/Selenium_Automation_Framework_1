package MyAutomatedProject.Tests;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import MyAutomatedProject.TestComponents.BaseTest;
import myAutomatedProject.pageobjects.CartPage;
import myAutomatedProject.pageobjects.CheckOutPage;
import myAutomatedProject.pageobjects.ConfirmationPage;
import myAutomatedProject.pageobjects.LandingPage;
import myAutomatedProject.pageobjects.OrderPage;
import myAutomatedProject.pageobjects.ProductCatalogue;

public class SubmitOrderTest extends BaseTest {

	// Product used in assertions for order history check
	String productName = "ZARA COAT 3";

	/**
	 * End-to-end purchase test. Uses data-driven input from JSON via
	 * getData() DataProvider. Flow:
	 * 1. Login
	 * 2. Add product to cart
	 * 3. Proceed to checkout and submit
	 * 4. Verify confirmation message
	 *
	 * @param input HashMap containing keys: email, password, products
	 */
	@Test(dataProvider = "getData", groups = { "Purchase" })
	public void submitOrder(HashMap<String, String> input) throws IOException, InterruptedException {

		// Login with provided credentials
		landingPage.loginApplication(input.get("email"), input.get("password"));

		// Add product to cart using product catalogue page object
		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		List<WebElement> products = productCatalogue.getProductlist();
		productCatalogue.addProductToCart(input.get("products"));
		productCatalogue.goToCart();

		// Navigate through cart to checkout and finalize order
		CartPage cartPage = new CartPage(driver);
		cartPage.goToCheckout();

		CheckOutPage checkOutPage = new CheckOutPage(driver);
		checkOutPage.country("India");
		checkOutPage.submit();

		// Verify confirmation message
		ConfirmationPage confirmationPage = new ConfirmationPage(driver);
		String confirmation = confirmationPage.confirm();
		Assert.assertTrue(confirmation.equalsIgnoreCase("THANKYOU FOR THE ORDER."));

	}

	/**
	 * Verifies that the previously ordered product appears in order
	 * history. This test depends on successful completion of submitOrder.
	 */
	@Test(dependsOnMethods = { "submitOrder" }, alwaysRun = true)
	public void OrderHistoryTest() throws InterruptedException {
		// Re-login and navigate to orders page
		landingPage.loginApplication("manisabehera19@gmail.com", "Maven@12");
		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		OrderPage orderPage = productCatalogue.goToOrdersPage();
		Assert.assertTrue(orderPage.VerifyOrderDisplay(productName));
	}
	
	
	
//	@DataProvider
//	public Object[][] getData()
//			{
//		 return new Object[][] {{"manisabehera19@gmail.com","Maven@12","ZARA COAT 3"},{"mbehera241@gmail.com","Maven@12","ADIDAS ORIGINAL"}};
//			}
	
	@DataProvider
	public Object [][] getData() throws IOException
	{
//		HashMap<String,String> map = new HashMap<String,String>();
//		map.put("email", "manisabehera19@gmail.com");
//		map.put("password", "Maven@12");
//		map.put("products", "ZARA COAT 3");
//		
//		HashMap<String,String> map1 = new HashMap<String,String>();
//		map1.put("email", "mbehera241@gmail.com");
//		map1.put("password", "Maven@12");
//		map1.put("products", "ADIDAS ORIGINAL");
		
		List<HashMap<String, String>> data = getJsonDatatoMap(System.getProperty("user.dir")+"\\src\\test\\java\\MyAutomatedProject\\data\\PurchaseOrder.json",StandardCharsets.UTF_8);
		return new Object [][] {{data.get(0)},{data.get(1)}};
		
	}

}
