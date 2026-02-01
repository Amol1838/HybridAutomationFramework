package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.WaitUtil;

public class ProductPage {
	
	protected WebDriver driver;
	
	public ProductPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="add-to-cart-sauce-labs-backpack")
	private WebElement addToCartBtn;
	
	@FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;
	
	public void addProductToCart() {
        WaitUtil.waitForClick(driver, addToCartBtn);
        addToCartBtn.click();
    }

    public String getCartCount() {
        WaitUtil.waitForVisibility(driver, cartBadge);
        return cartBadge.getText();
    }

}
