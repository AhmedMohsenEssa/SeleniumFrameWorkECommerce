package steps;

import static org.testng.Assert.assertEquals;

import E_Commerce.E2E_ECommerce.CartPage;
import E_Commerce.E2E_ECommerce.CheckoutPage;
import E_Commerce.E2E_ECommerce.Login;
import E_Commerce.E2E_ECommerce.ProductPage;
import E_Commerce.E2E_ECommerce.TestBase;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Ecommerce extends TestBase {
	Login homePage;
	ProductPage productPage ;
	CartPage cartPage;
	String productName = "Blackberry";
	String productPrice = "₹. 50000";


	@Given("I login to the application {string},{string}")
	public void i_login_to_the_application(String username, String password) {
		homePage = new Login(Driver);
		homePage.login(username, password);
		System.out.println("Login test completed successfully.");
	}
	@When("I add items to Cart and checkout")
	public void i_add_items_to_cart_and_checkout() {
		productPage = new ProductPage(Driver);
		productPage.addProductToCart(productName);
		assertEquals(productPage.getProductCount(), 4);
		System.out.println("Number of products available: " + productPage.getProductCount());
		productPage.proceedToCheckout();
	}

	@When("Validate the total price limit")
	public void validate_the_total_price_limit() {
		cartPage = new CartPage(Driver);
		cartPage.verifyProductInCart(productName, productPrice);
		System.out.println("Product verification in cart completed successfully.");
		cartPage.proceedToCheckout();	
	}

	@Then("select the country submit and verify Thankyou")
	public void select_the_country_submit_and_verify_thankyou() {
		CheckoutPage checkoutPage = new CheckoutPage(Driver);
		checkoutPage.enterLocation("in");	
	}
}