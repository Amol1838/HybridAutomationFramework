package tests;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import config.ConfigReader;
import pages.LoginPage;
import pages.ProductPage;

public class ProductTest extends BaseTest {
	
	@Test
	public void verifyAddToCart() throws Exception {
		LoginPage login=new LoginPage(getDriver());
		login.login(ConfigReader.get("username"), ConfigReader.get("password"));
		
		ProductPage product=new ProductPage(getDriver());
		product.addProductToCart();
		
		Assert.assertEquals(product.getCartCount(), "1");
	}
	

}
