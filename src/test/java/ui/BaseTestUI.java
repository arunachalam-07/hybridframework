package ui;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import base.DriverFactory;
import enums.Enums;
import utils.ConfigPropertyReader;

public class BaseTestUI {
 
  @BeforeClass(alwaysRun = true)
  public void setup() {
	  
	  DriverFactory.initDriver();
	  DriverFactory.getDriver().get(ConfigPropertyReader.getValue(Enums.BASE_URI).toString());
  }

//  @AfterClass(alwaysRun=true)
//  public void afterMethod() {
//		DriverFactory.removeDriver();
//  }

}
