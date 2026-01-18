package Ecommerce.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import Ecommerece.resources.ExtentReporterNg;

public class Listeners extends BaseTest implements ITestListener {
	
	
	ExtentReports extent = ExtentReporterNg.getReportObject();
	ExtentTest test;
	public void onTestStart(ITestResult result) {
	    // not implemented
		test = extent.createTest(result.getMethod().getMethodName());
	  }

	public void onTestSuccess(ITestResult result) {
	    // not implemented
		test.log(Status.PASS,"Test passed");
		
	  }

	 
	  public void onTestFailure(ITestResult result) {
	    // not implemented
		  test.fail(result.getThrowable());
		  
		  try {
			driver=(WebDriver) result.getTestClass().getRealClass().getField("driver")
					  .get(result.getInstance());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		  
		 String Filepath=null;;
		try {
			Filepath = getScreenshot(result.getMethod().getMethodName(),driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		  
		  test.addScreenCaptureFromPath(Filepath, result.getMethod().getMethodName());
		  
		  }

	
	  public void onTestSkipped(ITestResult result) {
	    // not implemented
	  }


	
	  public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
	  
	 
	  }

	
	  public void onStart(ITestContext context) {
	    // not implemented
	  }

	
	  public void onFinish(ITestContext context) {
	    // not implemented
		  
		  extent.flush();
	  }
	
	

}
