package base;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class DriverFactory {
	private DriverFactory() {
	}

	private static final ThreadLocal<WebDriver> driver = new ThreadLocal<WebDriver>();

	public static void initDriver() {
		FirefoxOptions options = new FirefoxOptions();
		options.addArguments("--start-maximized");
		driver.set(new FirefoxDriver(options));
		System.out.println("Driver initialized: " + Thread.currentThread().getId());
	}

	public static WebDriver getDriver() {
		return driver.get();
	}

	public static void removeDriver() {
		if (driver.get() != null) {
			driver.get().quit();
			driver.remove();
		}
	}

	public static String takeScreenshotBase64() {
		WebDriver currentDriver = getDriver();
		String screenshot = null;
		if (currentDriver != null) {
			screenshot = ((TakesScreenshot) currentDriver).getScreenshotAs(OutputType.BASE64);
		}
		return screenshot;
	}

}
