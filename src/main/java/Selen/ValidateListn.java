package Selen;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class ValidateListn implements ITestListener{

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println(result.getName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {

		System.out.println(result.getName());
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println(result.getName());
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println(result.getName());
	}

	
	
	
}
