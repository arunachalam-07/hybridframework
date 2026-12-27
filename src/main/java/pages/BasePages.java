package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.DriverFactory;

import static base.DriverFactory.getDriver;
import enums.Enums;
import utils.ConfigPropertyReader;

public class BasePages {
	private static final long defaultTimeout = Long
			.valueOf(String.valueOf(ConfigPropertyReader.getValue(Enums.EXPLICIT_WAIT)));

	protected BasePages() {
	}

	private static WebDriverWait getWait() {
		return new WebDriverWait(getDriver(), Duration.ofSeconds(defaultTimeout));
	}

	private static WebElement waitForClickable(By locator) {
		return getWait().until(ExpectedConditions.elementToBeClickable(locator));
	}

	private static WebElement waitForVisible(By locator) {
		return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	protected static void click(By locator) {
		waitForClickable(locator).click();
	}

	protected static void type(By locator, String text) {
		WebElement textElement = waitForVisible(locator);
		textElement.clear();
		textElement.sendKeys(text);
	}

	protected static void jsScroll(By locator) {
		WebElement element = waitForVisible(locator);
		((JavascriptExecutor) DriverFactory.getDriver()).executeScript("arguments[0].scrollIntoView({behavior: 'instant', block: 'center'})", element);

	}

	protected static boolean isDisplayed(By locator) {

		try {
			return waitForVisible(locator).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}
	

	protected static String getText(By locator) {
		WebElement textElement = waitForVisible(locator);
		return textElement.getText();
	}
	
	protected static void hoverElement(By locator)
	{
		Actions action= new Actions(getDriver());
		WebElement element=waitForVisible(locator);
		action.moveToElement(element).build().perform();
	}
	protected static void actionClick(By locator)
	{
		Actions action= new Actions(getDriver());
		WebElement element=waitForVisible(locator);
		action.moveToElement(element).build().perform();
		click(locator);
	}
	
	
	

}
