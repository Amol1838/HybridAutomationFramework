package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import base.BaseTest;
import io.qameta.allure.*;
import pages.LoginPage;
import utils.ExcelUtil;

@Epic("Authentication")
@Feature("Login Functionality")
public class LoginTest extends BaseTest {
	
	@DataProvider
    public Object[][] loginData() {
        return ExcelUtil.getTestData("LoginData");
    }

    @Test(dataProvider = "loginData")
    @Story("Valid and Invalid Login Scenarios")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyLoginWithMultipleUsers(String username,String password,String expected) {

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login(username, password);

        if (expected.equalsIgnoreCase("success")) {
            Assert.assertTrue(loginPage.isProductsPageDisplayed(),"Products page not displayed");
             
        } else {
            Assert.assertTrue(loginPage.isErrorDisplayed(),"Error message not displayed for invalid user");
        }
    }
}
