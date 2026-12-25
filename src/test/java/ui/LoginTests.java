package ui;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.DriverFactory;
import pages.HomePage;
import pages.LoginPage;

public class LoginTests extends BaseTestUI {
	
	@Test(groups = "ui")
	public void loginLogoutTest()
	{

		HomePage homePage=new HomePage();
		homePage.login();
		LoginPage loginPage=new LoginPage();
		loginPage.login("puma@puma.com", "123456789");
		System.out.println( loginPage.loggedinUserText());
		loginPage.logout();
//		Assert.assertTrue(false);
	
	}

}
