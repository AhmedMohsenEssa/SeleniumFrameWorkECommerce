package E_Commerce.E2E_ECommerce;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import io.cucumber.testng.AbstractTestNGCucumberTests;

public class TestBase extends AbstractTestNGCucumberTests {
	public static WebDriver Driver;
	
	@BeforeClass
	@Parameters ({"browser"})
	public void setUp(@Optional ("firefox-headless") String browser) {
		if (browser.equalsIgnoreCase("firefox")) {
			 Driver = new FirefoxDriver();
		} else if (browser.equalsIgnoreCase("chrome")) {
			 Driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("ie")) {
			 Driver = new InternetExplorerDriver();
		} else if (browser.equalsIgnoreCase("safari")) {
			 Driver = new SafariDriver();
		} 
		else if (browser.equalsIgnoreCase("chrome-headless")) {
		    ChromeOptions options = new ChromeOptions();
		    options.addArguments("--headless");
		    options.addArguments("--window-size=1920,1080");
		    Driver = new ChromeDriver(options);
		}

		else if (browser.equalsIgnoreCase("firefox-headless")) {
            FirefoxOptions options = new FirefoxOptions();
            options.addArguments("--headless");
            options.addArguments("--width=1920");
            options.addArguments("--height=1080");
            Driver = new FirefoxDriver(options);
        }
		else {
			throw new IllegalArgumentException("Browser not supported: " + browser);
		}
		Driver.manage().window().maximize();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Driver.get("https://rahulshettyacademy.com/loginpagePractise/#");
	}
	@AfterMethod
	public void TakeScreenShotOnFailure(ITestResult result) {
		if (result.getStatus() == ITestResult.FAILURE) {
			File Folder = new File("screenshots");
			if (!Folder.exists()) {
				Folder.mkdirs();
			}
			File screenshot = ((TakesScreenshot) Driver).getScreenshotAs(OutputType.FILE);
			String ScreenShotName = "screenshot_" + result.getName() + ".png";
			File destination = new File(Folder, ScreenShotName);
			try {
				FileUtils.copyFile(screenshot, destination);
			} catch (IOException e) {
				e.printStackTrace();
			}
			System.out.println("Test failed: " + result.getName());
		} else if (result.getStatus() == ITestResult.SUCCESS) {
			System.out.println("Test passed: " + result.getName());
		}
	}
	
	@AfterClass
	public void tearDown() {
	
			Driver.quit();
		
	}
}
