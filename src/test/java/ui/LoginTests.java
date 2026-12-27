package ui;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.DriverFactory;
import pages.HomePage;
import pages.LoginPage;
import pages.ProductsPage;

public class LoginTests extends BaseTestUI {
	
	@Test(groups = "ui",priority=1)
	public void loginTest()
	{

		HomePage homePage=new HomePage();
		homePage.login();
		LoginPage loginPage=new LoginPage();
		loginPage.login("puma@puma.com", "123456789");
		System.out.println( loginPage.loggedinUserText());
//		loginPage.logout();
//		Assert.assertTrue(false);
	
	}
	
	@Test(groups="ui",dependsOnMethods = "loginTest",priority = 2)
	public void addProductsTest()
	{
		ProductsPage productPage=new ProductsPage();
		productPage.clickDress("Sleeveless Dress");
		productPage.clickDress("Green Side Placket Detail T-Shirt");
		productPage.clickDress("Lace Top For Women");
//		productPage.clickDressModal("Frozen Tops For Kids");
	}

}
