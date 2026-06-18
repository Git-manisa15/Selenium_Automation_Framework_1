package MyAutomatedProject.Tests;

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

import myAutomatedProject.pageobjects.LandingPage;

/**
 * Simple standalone test with a main method used for quick manual runs
 * without the TestNG harness. Useful for quick debugging or exploratory
 * testing during development.
 */
public class StandAloneTest {

	public static void main(String[] args) throws InterruptedException {
		// Quick manual test: login, add product to cart, checkout and assert
//check
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();

		LandingPage landingPage = new LandingPage(driver);

		driver.get("https://rahulshettyacademy.com/client");
		driver.findElement(By.id("userEmail")).sendKeys("manisabehera19@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Maven@12");
		driver.findElement(By.id("login")).click();

		// Find the desired product and click its add-to-cart button
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		WebElement prod = products.stream()
				.filter(s -> s.findElement(By.cssSelector("b")).getText().equals("ZARA COAT 3"))
				.findFirst().orElse(null);
		prod.findElement(By.xpath("//b[text()='ZARA COAT 3']/parent::h5/parent::div/button[last()]")).click();

		// Wait for toast notification and proceed to cart
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		Thread.sleep(3000L);
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		Thread.sleep(2000L);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,5000)");
		Thread.sleep(2000L);
		driver.findElement(By.xpath("//button[text()='Checkout']")).click();

		// Enter country and select suggestion
		driver.findElement(By.xpath("//input[@placeholder='Select Country']")).sendKeys("India");
		JavascriptExecutor jsa = (JavascriptExecutor) driver;
		jsa.executeScript("window.scrollBy(0,5000)");
		Thread.sleep(3000L);
		driver.findElement(By.cssSelector(".ta-item:nth-of-type(2)")).click();

		driver.findElement(By.cssSelector(".action__submit")).click();

		String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		driver.close();

	}

}
