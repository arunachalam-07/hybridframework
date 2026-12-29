package pages;

import org.openqa.selenium.By;

public class PaymentPage extends BasePages {
	
	public static void fillPaymentDetails()
	{
		type(By.name("name_on_card"), "puma messi");
		type(By.name("card_number"), "12345678910111213141");
		type(By.name("cvc"),"312");
		type(By.name("expiry_month"),"12");
		type(By.name("expiry_year"), "2030");
	}
	public static void submitPayment()
	{
		click(By.id("submit"));
	}
	
	public static String messageVisible()
	{
		return getText(By.xpath("//b[contains(text(),'Order Placed!')]"));
	}

}
