package RahulShettyAcademy.Resources;

import org.testng.annotations.BeforeTest;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {
	
	@BeforeTest
	public static ExtentReports getReportObject() {
		
		//two clsses - ExtentReports, ExtentSparkReporter
		String reportPath = System.getProperty("user.dir") + "\\Reports\\index.html";
		
		//this class used to configuration purpose and where your path file should be stored
		//this class is helping class which is helping to create some configuration and that will finally report to its main class
		ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);
		reporter.config().setReportName("Web Automation Results");
		reporter.config().setDocumentTitle("Test Results");
		
		//Main class - driver your all reporting execution
		ExtentReports extent = new ExtentReports();;
		extent.attachReporter(reporter);
		extent.setSystemInfo("Tester", "Akshay Rohokale");
		
		return extent;
		
		//Using this extent object we are going to create entries for each and every test in the report
	}
}
