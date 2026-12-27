package pages;

import org.openqa.selenium.By;

public class ProductsPage extends BasePages{
	
	
	
	
	
	public void clickProductPageLink()
	{
		click(By.linkText("Products"));
	}
	
	
	public void clickDress(String dressName)
	{
		By dressLocator=By.xpath("//div[@class='single-products']/div/p[contains(text(),'"+dressName+"')]");
		By dressLocatorButton=By.xpath("//div[@class='product-overlay']/div/p[contains(text(),'"+dressName+"' )]/following-sibling::a[contains(@class,'add-to-cart')]");
		System.out.println("//div[@class='single-products']/div/p[contains(text(),'"+dressName+"')]");
		jsScroll(dressLocator);
		hoverElement(dressLocator);
		actionClick(dressLocatorButton);
		By continueButton=By.xpath("//button[contains(text(),'Continue Shopping')]"); 
		click(continueButton);
		
	}
	
	


}
