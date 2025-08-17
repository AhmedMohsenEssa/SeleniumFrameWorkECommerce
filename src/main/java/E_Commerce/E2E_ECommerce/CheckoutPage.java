package E_Commerce.E2E_ECommerce;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends PageBase {
	public CheckoutPage(WebDriver Driver) {
		super(Driver);
	}
	@FindBy(className = "filter-input")
	WebElement LocationField;
	
	@FindBy(css = ".suggestions>ul")
	List<WebElement> LocationSuggestions;
	
	@FindBy(css = ".btn-success")
	WebElement purchaseButton;
	
	public void enterLocation(String location) {
		setTextElementText(LocationField, location);
		for (WebElement suggestion : LocationSuggestions) {
			if (suggestion.getText().trim().equalsIgnoreCase("india")) {
				suggestion.click();
				System.out.println("Location " + "' selected successfully.");
				break;
			}
		}
	}
}
