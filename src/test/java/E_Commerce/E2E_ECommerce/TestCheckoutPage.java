package E_Commerce.E2E_ECommerce;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

public class TestCheckoutPage extends TestBase{
	Login homePage;
	ProductPage productPage ;
	CartPage cartPage;
	String productName = "Blackberry";
	String productPrice = "₹. 50000";
	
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
	
	@Test(priority = 3)
	public void UserCanVerifyProductInCart() {
	    cartPage = new CartPage(Driver);
		cartPage.verifyProductInCart(productName, productPrice);
		System.out.println("Product verification in cart completed successfully.");
		cartPage.proceedToCheckout();
	}
	@Test(priority = 4)
	public void userCanCheckout() {
		CheckoutPage checkoutPage = new CheckoutPage(Driver);
		checkoutPage.enterLocation("in");
	}
}
