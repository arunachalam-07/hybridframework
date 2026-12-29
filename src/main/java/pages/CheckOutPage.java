package pages;

import org.openqa.selenium.By;

import tools.jackson.core.ObjectReadContext.Base;

public class CheckOutPage extends BasePages {
	
	public static float getTotalAmount()
	{
		By totalAmountLocator=By.xpath("//b[contains(text(),'Total Amount')]/"
				+ "following::p[@class='cart_total_price']");
		float totalAmount=BasePages.extractAmount(BasePages.getText(totalAmountLocator), '.');
		System.out.println(totalAmount);
		return totalAmount;
	}
	
	public static void placeOrder()
	{
		click(By.partialLinkText("Place Order"));
	}

}
