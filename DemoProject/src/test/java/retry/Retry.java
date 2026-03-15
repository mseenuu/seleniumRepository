package retry;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;


//if any condition test case failure,then re execute with these method
public class Retry implements IRetryAnalyzer{
	
	int counter=0;
	int retryLimit =2;
	
	public boolean retry(ITestResult result) {
		
		if (counter < retryLimit) {
			counter++; //re execution
			return true;
		}
		return false; //stop execution
		
	}

}
