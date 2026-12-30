package listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import testcomponents.BaseTest;

public class RetryAnalyzer implements IRetryAnalyzer {
	int count=1;
	int maxTry=Integer.parseInt(BaseTest.prop.getProperty("MAX_NUMBER_OF_ATTEMPTS"));
	@Override
	public boolean retry(ITestResult result) {
		// TODO Auto-generated method stub
		if(count<maxTry) {
			count++;
			return true;
		}
		return false;
	}
}
