package E_Commerce.E2E_ECommerce;

import org.testng.annotations.Test;

public class TestLoginPage extends TestBase {

	@Test
	public void userCanLoginUsingEmailAndPassword() {
		Login homePage = new Login(Driver);
		homePage.login("rahulshettyacademy", "learning");
		System.out.println("Login test completed successfully.");
	}
}
