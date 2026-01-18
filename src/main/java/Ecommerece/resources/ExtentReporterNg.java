package Ecommerece.resources;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNg {
	
	public static ExtentReports getReportObject()
	{
		
		 String reportDir = System.getProperty("user.dir") + "/reports";
	        new File(reportDir).mkdirs();
	        String path = reportDir + "/index.html";
	        ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("WebAutomation results");
		reporter.config().setDocumentTitle("test results");
		
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Tester"	, "Dirash");
		return extent;
	}

}
