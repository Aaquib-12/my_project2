package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import base.BaseTest;
import utils.UtilKit;

public class MyTestNGListener extends BaseTest implements ITestListener{

	public void onTestStart(ITestResult result) {
		
	
	}

	public void onTestSuccess(ITestResult result) {
		
		String testcasename=result.getMethod().getMethodName();
		test.pass(testcasename + " is passed");
		test.addScreenCaptureFromPath(UtilKit.getScreenshot(testcasename));
		}

	public void onTestFailure(ITestResult result) {
		
		String testcasename=result.getMethod().getMethodName();
		
		test.fail(testcasename+" is failed");
		test.addScreenCaptureFromPath(UtilKit.getScreenshot(testcasename));
	
	}

	public void onTestSkipped(ITestResult result) {
		
	}

	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
	}

	public void onTestFailedWithTimeout(ITestResult result) {
		
	}

	public void onStart(ITestContext context) {
		
	}

	public void onFinish(ITestContext context) {
		
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
