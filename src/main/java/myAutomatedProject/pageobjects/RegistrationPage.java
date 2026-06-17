package myAutomatedProject.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import myAutomatedProject.AbstractComponents.AbstractComponents;

/**
 * Page object for user registration. Designed to follow the same style used
 * in the other page objects in this project (constructor, PageFactory,
 * helper methods from AbstractComponents).
 *
 * Note: CSS selectors / ids used here are examples and may need to be adjusted
 * to match the actual application under test.
 */
public class RegistrationPage extends AbstractComponents {

    WebDriver driver;

    public RegistrationPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Typical registration fields. Update selectors if your app uses
    // different attributes.
    @FindBy(id = "userName")
    WebElement userName;

    @FindBy(id = "userEmail")
    WebElement userEmail;

    @FindBy(id = "userPassword")
    WebElement userPassword;

    // Optional confirm password field (may not exist in all apps)
    @FindBy(id = "confirmPassword")
    WebElement confirmPassword;

    // Register / Submit button for the registration form
    @FindBy(id = "register")
    WebElement registerButton;

    // Success / error messages (selectors are examples)
    @FindBy(css = ".registration-success")
    WebElement successMessage;

    @FindBy(css = "[class*='flyInOut'], .error, .registration-error")
    WebElement errorMessage;

    /**
     * Fill registration form and submit. If the page contains a confirm
     * password field it will be filled with the same password.
     */
    public void registerUser(String name, String email, String password) throws InterruptedException {
        userName.sendKeys(name);
        userEmail.sendKeys(email);
        userPassword.sendKeys(password);
        try {
            // if confirm field is present, fill it
            confirmPassword.sendKeys(password);
        } catch (Exception e) {
            // Ignore if confirmPassword is not present in the DOM
        }
        // small pause to allow any javascript-driven validation to run
        sleep();
        registerButton.click();
    }

    public String getSuccessMessage() throws InterruptedException {
        waitForWebElementToAppear(successMessage);
        return successMessage.getText();
    }

    public String getErrorMessage() throws InterruptedException {
        scroll2();
        waitForWebElementToAppear(errorMessage);
        return errorMessage.getText();
    }

}

