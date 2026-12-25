package ui;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import base.DriverFactory;
import enums.Enums;
import utils.ConfigPropertyReader;

public class BaseTestUI {
 
  @BeforeMethod(alwaysRun = true)
  public void setup() {
	  
	  DriverFactory.initDriver();
	  DriverFactory.getDriver().get(ConfigPropertyReader.getValue(Enums.BASE_URI).toString());
  }

  @AfterMethod(alwaysRun=true)
  public void afterMethod() {
		DriverFactory.removeDriver();
  }

}
