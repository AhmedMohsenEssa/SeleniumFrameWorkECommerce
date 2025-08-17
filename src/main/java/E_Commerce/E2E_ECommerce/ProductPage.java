package E_Commerce.E2E_ECommerce;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductPage extends PageBase {
	
	public ProductPage(WebDriver Driver) {
		super(Driver);
	}
	
	@FindBy(className  = "my-4")
	public WebElement pageLabel;
	
	@FindBy(className = "card-title")
	List<WebElement> productTitles;
	
	@FindBy(className = "btn-info")
	List<WebElement> productDetailsButtons;
	
	public int getProductCount() {
		return productTitles.size();
	}
	
	public void addProductToCart(String productName) {
		for (int i = 0; i < productTitles.size(); i++) 
		{
			if (productTitles.get(i).getText().contains(productName)) 
			{
				js.executeScript("arguments[0].scrollIntoView(true);", productDetailsButtons.get(i));
				productDetailsButtons.get(i).click();
				System.out.println("Product '" + productName + "' added to cart successfully.");
				break;
			}
		}
		
	}
	@FindBy(className = "btn-primary")
	WebElement checkoutButton;
	public void proceedToCheckout() {
		js.executeScript("arguments[0].scrollIntoView(true);",checkoutButton);
		clickButton(checkoutButton);
		System.out.println("Proceeding to checkout.");
	}
	
	
}
