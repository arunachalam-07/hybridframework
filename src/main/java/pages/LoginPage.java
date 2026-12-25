package pages;

import org.openqa.selenium.By;

import base.DriverFactory;

public class LoginPage extends BasePages {
	
	
	private static By username=By.cssSelector("input[type='email'][data-qa='login-email']");
	private static By password=By.cssSelector("input[type='password'][data-qa='login-password']");
	private static By loginBtn=By.cssSelector("button[type='submit'][data-qa='login-button']");
	private static By logoutLink=By.partialLinkText("Logout");
	private static By loggedinUser=By.xpath("//a[contains(text(),'Logged in as')]/b");
	public void login(String userName,String passWord)
	{
		type(username,userName);
		type(password,passWord);
		click(loginBtn);
		
	}
	public void logout()
	{
		click(logoutLink);
	}
	
	public String loggedinUserText()
	{
		return getText(loggedinUser);
	}

}
