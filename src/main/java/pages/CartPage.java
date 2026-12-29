package pages;

import org.openqa.selenium.By;

import base.DriverFactory;

public class CartPage extends BasePages{
	
	public static void goToCart()
	{
		click(By.partialLinkText("Cart"));
	}
	
	public static void checkOut()
	{
		click(By.partialLinkText("Checkout"));
	}
	
	public static void removeItem()
	{
		click(By.xpath("a[@class='cart_quantity_delete']"));
	}
	
	public static float calculateTotalItem()
	{
		By totalAmount=By.xpath("//table[@id='cart_info_table']/tbody/tr/td[@class='cart_total']/p");
		float totalAmountValue=calculateTotalAmount(totalAmount);
		return totalAmountValue;
	}
	


}
