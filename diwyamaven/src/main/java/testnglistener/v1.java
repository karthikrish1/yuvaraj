package testnglistener;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

//implements ITestListener
//ITestListener: builtin interface :onStart, onfinish(), onTestsucess(), onTestFailure()

//rightclick=> source=> override/implement methods 
public class v1 implements ITestListener{

	public void onTestSuccess(ITestResult result) {
		System.out.println("sucess");
	}

	public void onTestFailure(ITestResult result) {
		System.out.println("failed");
	}

	public void onStart(ITestContext context) {
	System.out.println("started");
	}

	public void onFinish(ITestContext context) {
		System.out.println("finished");
	}

}
