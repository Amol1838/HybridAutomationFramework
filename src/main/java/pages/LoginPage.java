package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.qameta.allure.Step;
import utils.WaitUtil;

public class LoginPage {

	protected WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "user-name")
	private WebElement username;

	@FindBy(id = "password")
	private WebElement password;

	@FindBy(id = "login-button")
	private WebElement loginbutton;

	@FindBy(className = "title")
	private WebElement pageTitle;

	@FindBy(css = "h3[data-test='error']")
	private WebElement loginError;
    
	@Step("Login with username: {0}")
	public void login(String user, String pass) {
		username.sendKeys(user);
		password.sendKeys(pass);
		loginbutton.click();
	}

	public String getPageTitle() {
		WaitUtil.waitForVisibility(driver, pageTitle);
		return pageTitle.getText();
	}
	
	public boolean isErrorDisplayed() {
        return loginError.isDisplayed();
    }
	
	public boolean isProductsPageDisplayed() {
        WaitUtil.waitForVisibility(driver, pageTitle);
        return pageTitle.getText().equals("Products");
    }

}
