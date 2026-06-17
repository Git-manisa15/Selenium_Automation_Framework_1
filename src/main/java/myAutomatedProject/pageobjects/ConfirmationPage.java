package myAutomatedProject.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import myAutomatedProject.AbstractComponents.AbstractComponents;

/**
 * Page object for the order confirmation page. Exposes a method to read
 * the confirmation message displayed after a successful purchase.
 */
public class ConfirmationPage extends AbstractComponents {

	WebDriver driver;

	public ConfirmationPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Primary confirmation message element
	@FindBy(css = ".hero-primary")
	WebElement confirm;

	/**
	 * Returns the visible confirmation text after order completion.
	 *
	 * @return confirmation message text
	 */
	public String confirm() {
		return confirm.getText();
	}

}
