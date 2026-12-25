package pages;

import org.openqa.selenium.By;

public class HomePage extends BasePages {
	
	private static By loginLink=By.partialLinkText("Login");
	
	public void login()
	{
		click(loginLink);
	}
	


}
