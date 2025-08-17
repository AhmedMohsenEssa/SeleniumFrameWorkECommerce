package E_Commerce.E2E_ECommerce;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class PageBase {
	public static JavascriptExecutor js ;
	public PageBase(WebDriver Driver) {
		PageFactory.initElements(Driver, this);
		js = (JavascriptExecutor) Driver;
	}
	protected static void clickButton(WebElement button) {
		button.click();
	}
	protected static void setTextElementText(WebElement textElement, String value) {
		textElement.sendKeys(value);
	}
	protected static void clearText(WebElement element) {
		element.clear();
	}
	protected static void selectFromDropdownByValue(WebElement dropdown, String value) {
		Select select = new Select(dropdown);
		select.selectByVisibleText(value);
	}
	
	
}