package RahulShettyAcademy.TestComponents;

import java.util.HashMap;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import RahulShettyAcademy.Resources.ExtentReporterNG;

public class Listeners extends BaseTest implements ITestListener { 
	
	ExtentTest test;
    ExtentReports extent = ExtentReporterNG.getReportObject();
    ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>(); //Thread safe
    
	//Source - Override/implement methods
	@Override
	public void onTestStart(ITestResult result) {  //Code executes before any starts
		//Extent Report - create entry here
		test = extent.createTest(result.getMethod().getMethodName()); //Test case name
		extentTest.set(test); //assign unique thread ID(ErrorValidationTest) - mapping test object
	    //set()- it will store objects those are not thread safe
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		extentTest.get().log(Status.PASS, "Test Passed.");

		//Get the actual driver from class which is there in the result object
		try {
			//I can not use the test method to get the driver because fields are associated in class level but not method level
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
					
		} catch (Exception e) {
					
			e.printStackTrace();
		}
			
		// Retrieve HashMap from TestNG parameters
        @SuppressWarnings("unchecked")
		HashMap<String, String> input = (HashMap<String, String>) result.getParameters()[0];

        // Extract actual product name
        String productName = input.get("productName");  //For each product purchase & product error validation
        String invalidEmail = input.get("invalidEmail");  //For Login error validation
        String invalidCupon = input.get("invalidCuponCode"); 
        
		//Take screenshot & Attach it to report
		String filePath = null;  //Provide test case name which is Passed
		try {
			if(invalidCupon != null) {
				filePath = getScreenshot(result.getMethod().getMethodName() + "_" + invalidCupon, driver);
			} else if(productName != null) {
				filePath = getScreenshot(result.getMethod().getMethodName() + "_" + productName, driver);
			} else if(invalidEmail != null){
				filePath = getScreenshot(result.getMethod().getMethodName() + "_" + invalidEmail, driver);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		//Attach Filepath & Filename to extent report
		try {
			if(invalidCupon != null) {
				extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName() + "_" + invalidCupon);
			} else if(productName != null) {
				extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName() + "_" + productName); 
			} else if(invalidEmail != null){
				extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName() + "_" + invalidEmail);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onTestFailure(ITestResult result) {
		//Screenshot
		extentTest.get().log(Status.FAIL, "Test Failed."); //Test result error message
		extentTest.get().fail(result.getThrowable()); 
		//get()- it will extract the objects which are stored by set those were not thread safe
		
		//Get the actual driver from class which is there in the result object
		try {
			//I can not use the test meethod to get the driver because fields are associated in class level but not method level
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
			
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		
		//Retrieve HashMap from TestNG parameters
        @SuppressWarnings("unchecked")
		HashMap<String, String> input = (HashMap<String, String>) result.getParameters()[0];

        //Extract values from json
        String productName = input.get("productName");  //For each product purchase & product error validation
        String invalidEmail = input.get("invalidEmail");  //For Login error validation
		String invalidCupon = input.get("invalidCuponCode"); 
       
		//Take screenshot & Attach it to report
		String filePath = null;  //Provide test case name which is failed
		try {
			if(invalidCupon != null) {
				filePath = getScreenshot(result.getMethod().getMethodName() + "_" + invalidCupon, driver);
			} else if(productName != null) {
				filePath = getScreenshot(result.getMethod().getMethodName() + "_" + productName, driver);
			} else if(invalidEmail != null) {
				filePath = getScreenshot(result.getMethod().getMethodName() + "_" + invalidEmail, driver);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		//Attach Filepath & Filename to extent report
		try {
			if(invalidCupon != null) {
				extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName() + "_" + invalidCupon);
			} else if(productName != null) {
				extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName() + "_" + productName); 
			} else if(invalidEmail != null){
				extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName() + "_" + invalidEmail);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub	
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub		
	}

	@Override
	public void onFinish(ITestContext context) { //Final method which will execute at last
		
		if (extent != null) {
	        extent.flush(); // Crucial for writing output to the file system
	    }
	}
	
}
