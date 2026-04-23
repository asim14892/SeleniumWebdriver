package ListenersDemo;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportsManager implements ITestListener{
	
	public ExtentSparkReporter sparkReporter; //ui of report
	public ExtentReports extent; // common info updates in report
	public ExtentTest test;
	
	public void onStart(ITestContext context) {
		sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir")+"\\reports\\myreport.html");
		sparkReporter.config().setDocumentTitle("Automation Report");
		sparkReporter.config().setReportName("Functional Testing");
		sparkReporter.config().setTheme(Theme.DARK);
		
		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		
		extent.setSystemInfo("Computername", "localhost");
		extent.setSystemInfo("OperatingSystem", "Windows 10");
		extent.setSystemInfo("Tester Name", "Asim Anand");
		extent.setSystemInfo("Browser", "Chrome");
		
	  }
		

		 
	public void onTestSuccess(ITestResult result) {
		test = extent.createTest(result.getName());
		test.log(Status.PASS, "Test case passed is: "+result.getName());
		
		
		  }

		 
	public void onTestFailure(ITestResult result) {
		test = extent.createTest(result.getName());
		test.log(Status.FAIL, "Test case failed is: "+result.getName());
		test.log(Status.FAIL, "failed reason is: "+result.getThrowable());
		  }

		 
	public void onTestSkipped(ITestResult result) {
		test = extent.createTest(result.getName());
		test.log(Status.SKIP, "Test case skipped is: "+result.getName());
		  }

		 
		  
	public void onFinish(ITestContext context) {
			extent.flush();
		  }
	
	

}
