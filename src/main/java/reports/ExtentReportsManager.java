package reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportsManager {

	private ExtentReportsManager() {

	}

	public static ExtentReportsManager instance = null;

	public static ExtentReportsManager getInstance() {
		if (instance == null) {
			instance= new ExtentReportsManager();
		}
		return instance;
	}

	private static ThreadLocal<ExtentTest> exTestThread = new ThreadLocal<ExtentTest>();

	public static ExtentTest getTest() {
		return exTestThread.get();
	}

	public static void setTest(ExtentTest test) {
		exTestThread.set(test);
	}
	
	public static void removeTest()
	{
		exTestThread.remove();
	}

	private static ExtentReports reports;
	private static ExtentSparkReporter sparkReporter;

	public static void initReports() {
		if(reports==null)
		{
		reports = new ExtentReports();
		sparkReporter = new ExtentSparkReporter("index.html");
		reports.attachReporter(sparkReporter);
		}
	}

	public static void tearDownReports() {
		if(reports!=null)
		{
			reports.flush();
		}
	}
	
	public static void createTest(String testName)
	{
		ExtentTest test=reports.createTest(testName);
		setTest(test);
	}
	

}
