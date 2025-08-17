package E_Commerce.E2E_ECommerce;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends PageBase {
	public  CartPage(WebDriver Driver) {
		super(Driver);
	}
	@FindBy(css  = "h4.media-heading")
	WebElement ProductName;
	@FindBy(css = ".col-sm-1:nth-child(4)")
	WebElement productPrice;
	@FindBy(css = "[css=\"1\"]")
	WebElement totalPrice;
	@FindBy(css = ".btn-success")
	WebElement checkoutButton;
	
	public void verifyProductInCart(String expectedProductName, String expectedPrice) {
		String actualProductName = ProductName.getText();
		String actualPrice = productPrice.getText();
		if (actualProductName.equals(expectedProductName) && actualPrice.equals(expectedPrice)) {
			System.out.println("Product verification successful: " + actualProductName + " - " + actualPrice);
		} else {
			System.out.println("Product verification failed. Expected: " + expectedProductName + " - " + expectedPrice + ", but got: " + actualProductName + " - " + actualPrice);
		}
	}
	public void proceedToCheckout() {
		clickButton(checkoutButton);
	}
}

