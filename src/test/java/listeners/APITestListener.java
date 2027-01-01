package listeners;

import java.util.Arrays;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import utils.ExtentReporter;

public class APITestListener implements ITestListener {
	ExtentReports extent=ExtentReporter.getReportObject();
	ThreadLocal<ExtentTest> extentTest=new ThreadLocal<ExtentTest>();
    
    public void onTestStart(ITestResult result) {
    	String name=result.getMethod().getMethodName();
    	if(result.getParameters().length > 0) {
    		name+=""+Arrays.toString(result.getParameters());
    	}
    	extentTest.set(extent.createTest(name, result.getMethod().getDescription()));
    }

    public void onTestSuccess(ITestResult result) {
    	extentTest.get().pass("Test passed");
    	extentTest.remove();
    }

    public void onTestFailure(ITestResult result) {
    	if (extentTest.get() == null) onTestStart(result);
    	extentTest.get().fail(result.getThrowable());
    	extentTest.remove();
    }

    public void onTestSkipped(ITestResult result) {
    	if (extentTest.get() == null) onTestStart(result);
    	extentTest.get().log(Status.SKIP, "Test skipped");
    	extentTest.remove();
    }

    public void onStart(ITestContext context) {
    }

    public void onFinish(ITestContext context) {
    	extent.flush();
    }
}
