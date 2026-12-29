package ui;

import static org.testng.Assert.assertEquals;

import org.testng.ITestContext;
import org.testng.annotations.Test;

import pages.CartPage;
import pages.CheckOutPage;
import pages.HomePage;
import pages.LoginPage;
import pages.PaymentPage;
import pages.ProductsPage;

public class E2EOrderPlacement extends BaseTestUI {
	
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
	
	@Test(groups="ui",dependsOnMethods = "addProductsTest",priority = 3)
	public void cartCheckOut(ITestContext context)
	{
		CartPage cartPage=new CartPage();
		cartPage.goToCart();
		float cartAmount=cartPage.calculateTotalItem();
//		System.out.println(cartAmount);
//		context.setAttribute("cart_total_amount", cartAmount);
		CartPage.checkOut();
		CheckOutPage checkOutPage=new CheckOutPage();
		float totalAmount=checkOutPage.getTotalAmount();
		assertEquals(cartAmount==totalAmount, true);
		CheckOutPage.placeOrder();
		
		
		
		
		}
	@Test(groups="ui",dependsOnMethods = "cartCheckOut",priority = 4)
	public void payment()
	{
		PaymentPage.fillPaymentDetails();
		PaymentPage.submitPayment();
		
	}
	
	

}
