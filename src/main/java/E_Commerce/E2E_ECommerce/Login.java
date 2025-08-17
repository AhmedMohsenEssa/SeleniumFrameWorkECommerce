package E_Commerce.E2E_ECommerce;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Login extends PageBase {
	public Login(WebDriver Driver) {
		super(Driver);
	}
	@FindBy (id = "username")
    WebElement usernameField;
	@FindBy (id = "password")
	WebElement passwordField;
	@FindBy (id = "signInBtn")
	WebElement signInButton;
	public void login(String username, String password) {
		setTextElementText(usernameField, username);
		setTextElementText(passwordField, password);
		clickButton(signInButton);
	}
	
}
