package base;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import config.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
	
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public WebDriver getDriver() {
        return driver.get();
    }
	
	@BeforeMethod
	public void setUp() {
		
		String browser=ConfigReader.get("browser");
		
		if(browser.equalsIgnoreCase("chrome")) {
			ChromeOptions options = new ChromeOptions();

			// Disable password manager & security warnings
			
			//options.addArguments("--disable-notifications");
			//options.addArguments("--disable-infobars");
			//options.addArguments("--disable-save-password-bubble");
			//options.addArguments("user-data-dir=/tmp/chrome-test-profile");
			options.addArguments("--guest");

			WebDriverManager.chromedriver().setup();
			driver.set(new ChromeDriver(options));
		}
		else if (browser.equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();
            driver.set(new EdgeDriver());
        }
		
		getDriver().manage().window().maximize();
		getDriver().get(ConfigReader.get("url"));
	}
	
	@AfterMethod
	public void tearDown() {
		getDriver().quit();
	}

}
