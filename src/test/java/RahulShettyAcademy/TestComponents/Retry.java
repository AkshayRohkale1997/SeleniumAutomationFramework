package RahulShettyAcademy.TestComponents;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Retry implements IRetryAnalyzer {

	//if any test fails then from listeners class it will come here and ask us do i rerun again to make sure it is real failure?
	
	int count = 0;
	int maxTry = 1;
	
	@Override
	public boolean retry(ITestResult result) {
		
		if (count < maxTry) {
			count++;
			return true;  //Keep Retry
		}
		return false; //Stop retry
	}
	
}
