package testlisteners;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import base.DriverFactory;
import reports.ExtentReportsManager;

public class TestListeners implements ITestListener,ISuiteListener {

	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestStart(result);
		ExtentReportsManager.createTest(result.getMethod().getMethodName());
		for (String ele : result.getMethod().getGroups()) {
			ExtentReportsManager.getTest().assignCategory(ele);

		}
		
	}


	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSuccess(result);
		ExtentReportsManager.getTest().pass("Test Passed");
		if(DriverFactory.getDriver()!=null)
		{
		ExtentReportsManager.getTest().addScreenCaptureFromBase64String(DriverFactory.takeScreenshotBase64(),result.getMethod().getMethodName());
		}
		ExtentReportsManager.removeTest();
		 
	}

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailure(result);
		ExtentReportsManager.getTest().fail(result.getThrowable());
		if(DriverFactory.getDriver()!=null)
		{
		ExtentReportsManager.getTest().addScreenCaptureFromBase64String(DriverFactory.takeScreenshotBase64(),result.getMethod().getMethodName());
		}
		ExtentReportsManager.removeTest();
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSkipped(result);
		ExtentReportsManager.getTest().skip("Test Skipped");
		ExtentReportsManager.removeTest();
	}


	@Override
	public void onStart(ISuite suite) {
		// TODO Auto-generated method stub
		ISuiteListener.super.onStart(suite);
		ExtentReportsManager.initReports();
	}


	@Override
	public void onFinish(ISuite suite) {
		// TODO Auto-generated method stub
		ISuiteListener.super.onFinish(suite);
		ExtentReportsManager.tearDownReports();
	}

  
  
	

}
