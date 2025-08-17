package E_Commerce.E2E_ECommerce;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

public class TestProductPage extends TestBase {
	Login homePage;
	ProductPage productPage ;
	CartPage cartPage;
	String productName = "Blackberry";

	
	@Test(priority = 1)
	public void userCanLoginUsingEmailAndPassword() {
	    homePage = new Login(Driver);
		homePage.login("rahulshettyacademy", "learning");
		System.out.println("Login test completed successfully.");
	}

	@Test(priority = 2)
	public void userCanAddProductToCart() throws InterruptedException {
		//Thread.sleep(10000); // Wait for the page to load
	    productPage = new ProductPage(Driver);
		productPage.addProductToCart(productName);
		assertEquals(productPage.getProductCount(), 4);
		System.out.println("Number of products available: " + productPage.getProductCount());
		productPage.proceedToCheckout();
	}
	
}
